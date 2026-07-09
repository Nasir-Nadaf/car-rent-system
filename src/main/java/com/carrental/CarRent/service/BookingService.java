package com.carrental.CarRent.service;
import com.carrental.CarRent.entity.Booking;
import java.time.LocalDate;
import java.util.List;
public interface BookingService {
    Booking create(CreateBookingRequest req);
    Booking processReturn(Long bookingId, LocalDate actualReturnDate);
    List<Booking> findByUser(Long userId);
    Booking get(Long id);

    record CreateBookingRequest(Long carId, Long userId, Long customerId, LocalDate startDate, LocalDate endDate) {}
}
