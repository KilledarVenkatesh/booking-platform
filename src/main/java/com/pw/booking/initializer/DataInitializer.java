package com.pw.booking.initializer;


import com.pw.booking.model.Show;
import com.pw.booking.model.Seat;
import com.pw.booking.repository.ShowRepository;
import com.pw.booking.repository.SeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.context.annotation.Configuration;


import java.util.ArrayList;
import java.util.List;

@Configuration
@Profile("local")
public class DataInitializer implements CommandLineRunner {

    private final ShowRepository showRepository;
    private final SeatRepository seatRepository;

    @Autowired
    public DataInitializer(ShowRepository showRepository, SeatRepository seatRepository) {
        this.showRepository = showRepository;
        this.seatRepository = seatRepository;
    }

    @Override
    public void run(String... args) {

        
        if (showRepository.count() > 0) {
            return;
        }

      
        Show show = Show.builder()
                        .movieName("Inception")
                        .theatreName("PVR Cinemas")
                        .city("Bangalore")
                        .showDate("2025-01-01")
                        .showTime("10:00 AM")
                        .build();

        show = showRepository.save(show);

        
        List<Seat> seats = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            Seat seat = Seat.builder()
                        .showId(show.getId())
                        .seatNumber("A" + i)
                        .status("AVAILABLE")
                        .build();
            seats.add(seat);
        }

        seatRepository.saveAll(seats);

        System.out.println("✅ Sample Show and Seats initialized successfully");
    }
}