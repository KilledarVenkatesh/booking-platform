package com.pw.booking.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AccessLevel;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Show {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String movieName;
    private String theatreName;
    private String city;
    private String showDate;
    private String showTime;

    private Show(Builder builder) {
        this.movieName = builder.movieName;
        this.theatreName = builder.theatreName;
        this.city = builder.city;
        this.showDate = builder.showDate;
        this.showTime = builder.showTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String movieName;
        private String theatreName;
        private String city;
        private String showDate;
        private String showTime;

        public Builder movieName(String movieName) {
            this.movieName = movieName;
            return this;
        }

        public Builder theatreName(String theatreName) {
            this.theatreName = theatreName;
            return this;
        }

        public Builder city(String city) {
            this.city = city;
            return this;
        }

        public Builder showDate(String showDate) {
            this.showDate = showDate;
            return this;
        }

        public Builder showTime(String showTime) {
            this.showTime = showTime;
            return this;
        }

        public Show build() {
            return new Show(this);
        }
    }
}