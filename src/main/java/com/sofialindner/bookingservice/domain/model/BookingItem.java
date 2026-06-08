package com.sofialindner.bookingservice.domain.model;

import com.sofialindner.bookingservice.domain.exception.InvalidBookingItemException;

import java.util.UUID;

public class BookingItem {
    private final UUID id;
    private final BookingItemType type;
    private final UUID referenceId;
    private final Long quantity;

    private BookingItem(UUID id, BookingItemType type, UUID referenceId, Long quantity) {
        this.id = id;
        this.type = type;
        this.referenceId = referenceId;
        this.quantity = quantity;
    }

    public static BookingItem seat(UUID seatId) {
        return new BookingItem(
            UUID.randomUUID(),
            BookingItemType.SEAT,
            seatId,
            1L
        );
    }

    public static BookingItem section(
            UUID sectionId,
            long quantity
    ) {
        if (quantity <= 0) {
            throw new InvalidBookingItemException(
                    "Quantity must be greater than zero"
            );
        }

        return new BookingItem(
                UUID.randomUUID(),
                BookingItemType.SECTION,
                sectionId,
                quantity
        );
    }
}
