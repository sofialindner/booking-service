package com.sofialindner.bookingservice.application.command;

import java.util.UUID;

public record ExpireBookingCommand(UUID bookingId) {
}
