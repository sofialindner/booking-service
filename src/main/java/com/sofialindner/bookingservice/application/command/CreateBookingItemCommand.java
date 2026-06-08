package com.sofialindner.bookingservice.application.command;

import com.sofialindner.bookingservice.domain.model.BookingItemType;

import java.util.UUID;

public record CreateBookingItemCommand(
        BookingItemType type,
        UUID referenceId,
        long quantity
) {
}