package com.sofialindner.bookingservice.domain.exception;

public class BookingAlreadyConfirmedException extends InvalidBookingStateException {
    public BookingAlreadyConfirmedException() {
      super("Booking is already confirmed");
    }
}