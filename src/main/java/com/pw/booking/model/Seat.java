package com.pw.booking.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AccessLevel;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Version;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long showId;
    private String seatNumber;
    private String status;

    @Version
    private Integer version;

    private Seat(Builder builder) {
        this.showId = builder.showId;
        this.seatNumber = builder.seatNumber;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Long showId;
        private String seatNumber;
        private String status;

        public Builder showId(Long showId) {
            this.showId = showId;
            return this;
        }

        public Builder seatNumber(String seatNumber) {
            this.seatNumber = seatNumber;
            return this;
        }

        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public Seat build() {
            return new Seat(this);
        }
    }

    public void setStatus(String status) {
        this.status = status;
    }
}