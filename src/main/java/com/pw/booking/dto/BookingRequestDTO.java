package com.pw.booking.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class BookingRequestDTO {

    private List<Long> seatIds;
    private String userId;

    public List<Long> getSeatIds() {
        return seatIds;
    }

    public void setSeatIds(List<Long> seatIds) {
        this.seatIds = seatIds;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
