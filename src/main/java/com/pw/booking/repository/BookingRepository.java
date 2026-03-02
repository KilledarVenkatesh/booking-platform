package com.pw.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pw.booking.model.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}