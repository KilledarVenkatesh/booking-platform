package com.pw.booking.controller;

import com.pw.booking.model.Show;
import com.pw.booking.service.ShowService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;

@RestController
@RequestMapping("/api")
@Tag(name = "Show APIs", description = "APIs for browsing movie shows")
public class ShowController {

    private final ShowService showService;

    public ShowController(ShowService showService) {
        this.showService = showService;
    }

    @Operation(
        summary = "Browse shows by movie, city and date",
        description = "Returns theatres and show timings for a selected movie in a city on a given date"
    )
    @GetMapping("/shows")
    public List<Show> browseShows(
            @RequestParam String movieName,
            @RequestParam String city,
            @RequestParam String showDate) {

        return showService.browseShows(movieName, city, showDate);
    }
}