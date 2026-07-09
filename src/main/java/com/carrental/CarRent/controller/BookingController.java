package com.carrental.CarRent.controller;

import com.carrental.CarRent.dto.CreateBookingDto;
import com.carrental.CarRent.entity.Booking;
import com.carrental.CarRent.service.BookingService;
import com.carrental.CarRent.service.BookingService.CreateBookingRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<Booking> create(@RequestBody CreateBookingDto dto) {
        CreateBookingRequest req = new CreateBookingRequest(dto.getCarId(), dto.getUserId(), dto.getCustomerId(), dto.getStartDate(), dto.getEndDate());
        return ResponseEntity.ok(bookingService.create(req));
    }

    @PutMapping("/{id}/return")
    public ResponseEntity<Booking> processReturn(@PathVariable Long id, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate actualReturnDate) {
        return ResponseEntity.ok(bookingService.processReturn(id, actualReturnDate));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Booking>> byUser(@PathVariable Long userId) {
        return ResponseEntity.ok(bookingService.findByUser(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Booking> get(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.get(id));
    }
}
