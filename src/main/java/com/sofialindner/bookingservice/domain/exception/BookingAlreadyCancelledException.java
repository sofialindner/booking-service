package com.sofialindner.bookingservice.domain.exception;

public class BookingAlreadyCancelledException extends InvalidBookingStateException {
    public BookingAlreadyCancelledException() {
        super("Booking is already cancelled");
    }
}
