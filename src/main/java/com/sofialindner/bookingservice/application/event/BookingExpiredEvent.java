package com.sofialindner.bookingservice.application.event;

import java.time.Instant;
import java.util.UUID;

public record BookingExpiredEvent(
        UUID bookingId,
        UUID sessionId,
        UUID customerId,
        Instant expiredAt
) {
}
