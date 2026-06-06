package com.sofialindner.bookingservice.domain.repository;

import com.sofialindner.bookingservice.domain.model.Booking;

import java.util.Optional;
import java.util.UUID;

public interface BookingRepository {
    Booking save(Booking booking);
    Optional<Booking> findById(UUID id);
}
