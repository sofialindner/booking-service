package com.sofialindner.bookingservice.domain.model;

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

    public static BookingItem section(UUID sectionId, long quantity) {
        return new BookingItem(
            UUID.randomUUID(),
            BookingItemType.SECTION,
            sectionId,
            quantity
        );
    }
}
