package com.pw.booking.repository;

import com.pw.booking.model.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ShowRepository extends JpaRepository<Show, Long> {

     List<Show> findByMovieNameAndCityAndShowDate(
            String movieName,
            String city,
            String showDate
    );
}