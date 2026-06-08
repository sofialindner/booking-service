package com.sofialindner.bookingservice.application.command;

import java.util.List;
import java.util.UUID;

public record CreateBookingCommand(
        UUID sessionId,
        UUID customerId,
        List<CreateBookingItemCommand> items
) {
}