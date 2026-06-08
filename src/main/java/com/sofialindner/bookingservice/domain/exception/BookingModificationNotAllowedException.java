package com.sofialindner.bookingservice.domain.exception;

public class BookingModificationNotAllowedException extends RuntimeException {
    public BookingModificationNotAllowedException() {
        super("Only pending bookings can be modified");
    }
}
