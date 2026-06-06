package com.sofialindner.bookingservice.domain.exception;

public class BookingNotConfirmableException extends InvalidBookingStateException {
    public BookingNotConfirmableException() {
      super("Only reserved bookings can be confirmed");
    }
}

