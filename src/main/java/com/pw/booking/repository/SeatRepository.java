package com.pw.booking.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.pw.booking.model.Seat;

public interface SeatRepository extends JpaRepository<Seat, Long> {
}