package com.pdui.booking.repository;

import com.pdui.booking.domain.Booking;
import com.pdui.booking.domain.BookingId;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class InMemoryBookingRepository implements BookingRepository {

    private final List<Booking> bookings;

    public InMemoryBookingRepository() {
        this.bookings = new ArrayList<>();
    }

    @Override
    public Optional<Booking> findById(BookingId bookingId) {
        return bookings.stream()
                .filter(booking -> booking.getId().equals(bookingId))
                .findFirst();
    }

    @Override
    public List<Booking> findAll() {
        return List.copyOf(bookings);
    }

    @Override
    public Booking save(Booking booking) {
        bookings.add(booking);
        return booking;
    }
}
