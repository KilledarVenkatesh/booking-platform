package com.pw.booking.controller;

import com.pw.booking.model.Booking;
import com.pw.booking.dto.BookingRequestDTO;
import com.pw.booking.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/api/bookings")
@Tag(name = "Booking APIs", description = "APIs for booking movie seats")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    @Operation(summary = "Book movie seats", description = "Book movie seats for a user")
    public Booking bookSeats(@RequestBody BookingRequestDTO request) {
        return bookingService.bookSeats(
                request.getSeatIds(),   
                request.getUserId()     
        );
    }
}