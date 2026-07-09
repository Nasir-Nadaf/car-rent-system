package com.carrental.CarRent.dto;
import lombok.Data;
import java.time.LocalDate;
@Data
public class CreateBookingDto {
    private Long carId;
    private Long userId; // optional for online user booking
    private Long customerId; // optional for offline booking
    private LocalDate startDate;
    private LocalDate endDate;
}
