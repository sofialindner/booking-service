package com.sofialindner.bookingservice.domain.model;

import com.sofialindner.bookingservice.domain.exception.BookingAlreadyCancelledException;
import com.sofialindner.bookingservice.domain.exception.BookingAlreadyConfirmedException;
import com.sofialindner.bookingservice.domain.exception.BookingNotConfirmableException;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Booking {
    private final UUID id;
    private final UUID sessionId;
    private final UUID customerId;

    private BookingStatus status;

    private final Instant createdAt;
    private final Instant expiresAt;

    private final List<BookingItem> items;

    private Booking(UUID id, UUID sessionId, UUID customerId, BookingStatus status, Instant createdAt, Instant expiresAt) {
        this.id = id;
        this.sessionId = sessionId;
        this.customerId = customerId;
        this.status = status;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
        this.items = new ArrayList<>();
    }

    public static Booking create(
            UUID sessionId,
            UUID customerId
    ) {
        return new Booking(
            UUID.randomUUID(),
            sessionId,
            customerId,
            BookingStatus.PENDING,
            Instant.now(),
            Instant.now().plusSeconds(60)
        );
    }

    public void confirm() {
        if (status == BookingStatus.CONFIRMED) {
            throw new BookingAlreadyConfirmedException();
        }

        if (status != BookingStatus.RESERVED) {
            throw new BookingNotConfirmableException();
        }

        status = BookingStatus.CONFIRMED;
    }

    public void cancel() {
        if (status == BookingStatus.CANCELLED) {
            throw new BookingAlreadyCancelledException();
        }


        status = BookingStatus.CANCELLED;
    }
}
