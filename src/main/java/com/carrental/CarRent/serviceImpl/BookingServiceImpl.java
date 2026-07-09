package com.carrental.CarRent.serviceImpl;

import com.carrental.CarRent.entity.*;
import com.carrental.CarRent.model.BookingStatus;
import com.carrental.CarRent.model.CarStatus;
import com.carrental.CarRent.model.PaymentMethod;
import com.carrental.CarRent.repository.*;
import com.carrental.CarRent.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityNotFoundException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {
    private final BookingRepository bookingRepo;
    private final CarRepository carRepo;
    private final CustomerRepository customerRepo;
    private final UserRepository userRepo;
    private final PaymentRepository paymentRepo;

    @Override
    @Transactional
    public Booking create(CreateBookingRequest req) {
        Car car = carRepo.findById(req.carId()).orElseThrow(() -> new EntityNotFoundException("Car not found"));
        // check overlap
        List<Booking> overlaps = bookingRepo.findByCarIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(req.carId(), req.endDate(), req.startDate());
        if (!overlaps.isEmpty()) throw new IllegalStateException("Car not available for the selected dates");

        long days = ChronoUnit.DAYS.between(req.startDate(), req.endDate()) + 1;
        if (days <= 0) throw new IllegalArgumentException("Invalid dates");

        Booking b = new Booking();
        b.setCar(car);
        if (req.userId() != null) userRepo.findById(req.userId()).ifPresent(b::setUser);
        if (req.customerId() != null) customerRepo.findById(req.customerId()).ifPresent(b::setCustomer);

        b.setStartDate(req.startDate());
        b.setEndDate(req.endDate());
        b.setDays((int) days);
        b.setRentPerDay(car.getPricePerDay());
        b.setTotalRent(car.getPricePerDay().multiply(BigDecimal.valueOf(days)));
        b.setStatus(BookingStatus.BOOKED);

        car.setStatus(CarStatus.BOOKED);
        carRepo.save(car);
        return bookingRepo.save(b);
    }

    @Override
    @Transactional
    public Booking processReturn(Long bookingId, LocalDate actualReturnDate) {
        Booking b = bookingRepo.findById(bookingId).orElseThrow(() -> new EntityNotFoundException("Booking not found"));
        if (b.getStatus() == BookingStatus.RETURNED) throw new IllegalStateException("Already returned");

        b.setActualReturnDate(actualReturnDate);
        if (actualReturnDate.isAfter(b.getEndDate())) {
            long lateDays = ChronoUnit.DAYS.between(b.getEndDate(), actualReturnDate);
            // example fine: rentPerDay * lateDays * 1.2
            BigDecimal fine = b.getRentPerDay().multiply(BigDecimal.valueOf(lateDays)).multiply(new BigDecimal("1.2"));
            b.setFine(fine);
        } else {
            b.setFine(BigDecimal.ZERO);
        }
        b.setStatus(BookingStatus.RETURNED);
        Car car = b.getCar();
        car.setStatus(CarStatus.AVAILABLE);
        carRepo.save(car);
        bookingRepo.save(b);

        // persist payment record (total rent + fine)
        BigDecimal amount = b.getTotalRent().add(b.getFine() == null ? BigDecimal.ZERO : b.getFine());
        Payment p = Payment.builder().booking(b).amount(amount).method(PaymentMethod.CASH).build();
        paymentRepo.save(p);
        return b;
    }

    @Override
    public List<Booking> findByUser(Long userId) {
        return bookingRepo.findByUserId(userId);
    }

    @Override
    public Booking get(Long id) {
        return bookingRepo.findById(id).orElseThrow(() -> new EntityNotFoundException("Booking not found"));
    }
}
