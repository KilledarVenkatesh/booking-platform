
package com.pw.booking.service;

import com.pw.booking.model.Show;
import com.pw.booking.repository.ShowRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ShowService {

    private final ShowRepository showRepository;

    public ShowService(ShowRepository showRepository) {
        this.showRepository = showRepository;
    }

    @Transactional(readOnly = true)
    public List<Show> browseShows(String movieName, String city, String showDate) {
        return showRepository.findByMovieNameAndCityAndShowDate(movieName, city, showDate);
    }
}
