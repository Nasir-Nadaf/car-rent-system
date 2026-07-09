package com.carrental.CarRent.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.carrental.CarRent.entity.Booking;
import com.carrental.CarRent.model.BookingStatus;


public interface BookingRepository extends JpaRepository<Booking, Long> {
List<Booking> findByUserId(Long userId);
List<Booking> findByCarId(Long carId);
List<Booking> findByStatus(BookingStatus status);


@Query("select b from Booking b where b.car.id = :carId and not (b.endDate < :start or b.startDate > :end) and b.status IN ('BOOKED','ONGOING')")
List<Booking> findOverlapping(@Param("carId") Long carId, @Param("start") LocalDate start, @Param("end") LocalDate end);
List<Booking> findByCarIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(Long carId, LocalDate endDate,
		LocalDate startDate);
}
