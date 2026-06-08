package com.sofialindner.bookingservice.domain.exception;

public class InvalidBookingItemException extends RuntimeException {
    public InvalidBookingItemException(String message) {
        super(message);
    }
}
