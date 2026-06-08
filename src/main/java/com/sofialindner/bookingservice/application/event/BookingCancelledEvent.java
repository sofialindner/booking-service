package com.sofialindner.bookingservice.application.event;

import java.time.Instant;
import java.util.UUID;

public record BookingCancelledEvent(
        UUID bookingId,
        UUID sessionId,
        UUID customerId,
        Instant cancelledAt
) {
}
