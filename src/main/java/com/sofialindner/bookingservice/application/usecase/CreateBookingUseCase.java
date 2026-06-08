package com.sofialindner.bookingservice.application.usecase;

import com.sofialindner.bookingservice.application.command.CreateBookingCommand;
import com.sofialindner.bookingservice.application.event.BookingCreatedEvent;
import com.sofialindner.bookingservice.domain.model.Booking;
import com.sofialindner.bookingservice.domain.model.BookingItem;
import com.sofialindner.bookingservice.domain.repository.BookingRepository;
import com.sofialindner.bookingservice.ports.outbound.BookingEventPublisher;

import java.util.UUID;

public class CreateBookingUseCase {

    private final BookingRepository bookingRepository;

    private final BookingEventPublisher eventPublisher;

    public CreateBookingUseCase(
            BookingRepository bookingRepository,
            BookingEventPublisher eventPublisher
    ) {
        this.bookingRepository = bookingRepository;
        this.eventPublisher = eventPublisher;
    }

    public UUID execute(CreateBookingCommand command) {

        Booking booking = Booking.create(
                command.sessionId(),
                command.customerId()
        );

        command.items().forEach(item -> {

            BookingItem bookingItem =
                    switch (item.type()) {
                        case SEAT -> BookingItem.seat(
                                item.referenceId()
                        );
                        case SECTION -> BookingItem.section(
                                item.referenceId(),
                                item.quantity()
                        );
                    };

            booking.addItem(bookingItem);
        });

        bookingRepository.save(booking);

        eventPublisher.publish(
                new BookingCreatedEvent(
                        booking.getId(),
                        booking.getSessionId(),
                        booking.getCustomerId(),
                        booking.getCreatedAt()
                )
        );

        return booking.getId();
    }
}
