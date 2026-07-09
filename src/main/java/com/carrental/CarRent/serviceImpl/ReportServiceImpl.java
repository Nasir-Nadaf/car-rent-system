package com.carrental.CarRent.serviceImpl;

import com.carrental.CarRent.repository.PaymentRepository;
import com.carrental.CarRent.repository.BookingRepository;
import com.carrental.CarRent.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {
    private final PaymentRepository paymentRepo;
    private final BookingRepository bookingRepo;

    @Override
    public Map<LocalDate, BigDecimal> dailyRevenue(LocalDate from, LocalDate to) {
        // Simple implementation: iterate payments and aggregate by date
        Map<LocalDate, BigDecimal> map = new TreeMap<>();
        paymentRepo.findAll().forEach(p -> {
            LocalDate d = p.getPaymentDate().toLocalDate();
            if ((from == null || !d.isBefore(from)) && (to == null || !d.isAfter(to))) {
                map.put(d, map.getOrDefault(d, BigDecimal.ZERO).add(p.getAmount()));
            }
        });
        return map;
    }

    @Override
    public List<Object[]> topRentedCars(int limit) {
        // Use bookingRepo to compute counts (simple approach in memory)
        List<Object[]> out = new ArrayList<>();
        // group by car id
        Map<Long, Long> counts = new HashMap<>();
        bookingRepo.findAll().forEach(b -> counts.merge(b.getCar().getId(), 1L, Long::sum));
        counts.entrySet().stream()
                .sorted(Map.Entry.<Long, Long>comparingByValue().reversed())
                .limit(limit)
                .forEach(e -> out.add(new Object[]{ e.getKey(), e.getValue() }));
        return out;
    }
}
