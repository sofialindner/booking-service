package com.sofialindner.bookingservice.domain.model;

import com.sofialindner.bookingservice.domain.exception.*;

import java.time.Duration;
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
    private static final Duration RESERVATION_DURATION =
            Duration.ofMinutes(5);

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

    public UUID getId() {
        return id;
    }

    public UUID getSessionId() {
        return sessionId;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public List<BookingItem> getItems() {
        return items;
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
            Instant.now().plus(RESERVATION_DURATION)
        );
    }

    public void reserve() {
        if (status == BookingStatus.RESERVED) {
            return;
        }

        if (status != BookingStatus.PENDING) {
            throw new BookingNotReservableException();
        }

        status = BookingStatus.RESERVED;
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

    public void expire() {
        if (status == BookingStatus.EXPIRED) {
            return;
        }

        if (status == BookingStatus.CONFIRMED || status == BookingStatus.CANCELLED) {
            throw new BookingNotExpirableException();
        }

        status = BookingStatus.EXPIRED;
    }

    public void addItem(BookingItem item) {
        if (status != BookingStatus.PENDING) {
            throw new BookingModificationNotAllowedException();
        }

        items.add(item);
    }

    public boolean isExpired() {
        return Instant.now().isAfter(expiresAt);
    }
}
