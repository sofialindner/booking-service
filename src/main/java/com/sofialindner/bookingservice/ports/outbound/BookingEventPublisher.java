package com.sofialindner.bookingservice.ports.outbound;

import com.sofialindner.bookingservice.application.event.BookingCancelledEvent;
import com.sofialindner.bookingservice.application.event.BookingCreatedEvent;
import com.sofialindner.bookingservice.application.event.BookingExpiredEvent;

public interface BookingEventPublisher {

    void publish(BookingCreatedEvent event);

    void publish(BookingCancelledEvent event);

    void publish(BookingExpiredEvent event);
}