package com.sofialindner.bookingservice.domain.exception;

public class BookingNotReservableException extends InvalidBookingStateException {
    public BookingNotReservableException() {
      super("Only pending bookings can be reserved");
    }
}
