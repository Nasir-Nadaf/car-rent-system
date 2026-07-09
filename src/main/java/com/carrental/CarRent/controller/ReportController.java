package com.carrental.CarRent.controller;

import com.carrental.CarRent.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {
    private final ReportService reportService;

    @GetMapping("/revenue")
    public ResponseEntity<Map<LocalDate, java.math.BigDecimal>> revenue(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return ResponseEntity.ok(reportService.dailyRevenue(from, to));
    }

    @GetMapping("/top-cars")
    public ResponseEntity<List<Object[]>> topCars(@RequestParam(defaultValue = "10") int limit) {
        return ResponseEntity.ok(reportService.topRentedCars(limit));
    }
}
