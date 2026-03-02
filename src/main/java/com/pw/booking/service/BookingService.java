package com.pw.booking.service;

import com.pw.booking.model.Booking;
import com.pw.booking.model.Seat;
import com.pw.booking.repository.BookingRepository;
import com.pw.booking.repository.SeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookingService {

    private final SeatRepository seatRepository;
    private final BookingRepository bookingRepository;

    @Autowired
    public BookingService(SeatRepository seatRepository,
                          BookingRepository bookingRepository) {
        this.seatRepository = seatRepository;
        this.bookingRepository = bookingRepository;
    }

    /**
     * Books seats for a given user.
     * seatIds: List of seat ids to be booked
     * userId: Id of the user making the booking
     */
    @Transactional
    public Booking bookSeats(List<Long> seatIds, String userId) {

        
        List<Seat> seats = seatRepository.findAllById(seatIds);

        if (seats.isEmpty()) {
            throw new IllegalArgumentException("No seats found for given ids");
        }

        for (Seat seat : seats) {
            if (!"AVAILABLE".equals(seat.getStatus())) {
                throw new IllegalStateException(
                        "Seat " + seat.getSeatNumber() + " is not available"
                );
            }
        }

        for (Seat seat : seats) {
            seat.setStatus("LOCKED");
        }
        seatRepository.saveAll(seats);

        Long showId = seats.get(0).getShowId();
        double totalPrice = seats.size() * 100.0;

        Booking booking = Booking.builder()
                                .showId(showId)
                                .userId(userId)
                                .status("PENDING")
                                .totalAmount(totalPrice)
                                .build();

        booking = bookingRepository.save(booking);

        for (Seat seat : seats) {
            seat.setStatus("BOOKED");
        }
        seatRepository.saveAll(seats);

        return booking;
    }
}