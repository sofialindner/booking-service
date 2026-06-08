package com.sofialindner.bookingservice.domain.exception;

public class BookingNotExpirableException extends InvalidBookingStateException {
    public BookingNotExpirableException() {
        super("Only reserved bookings can expire");
    }
}
