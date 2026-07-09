package com.carrental.CarRent.service;
import java.time.LocalDate;
import java.util.Map;
public interface ReportService {
    Map<LocalDate, java.math.BigDecimal> dailyRevenue(LocalDate from, LocalDate to);
    java.util.List<Object[]> topRentedCars(int limit);
}
