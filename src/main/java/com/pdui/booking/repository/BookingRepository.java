package com.pdui.booking.repository;

import com.pdui.booking.domain.Booking;
import com.pdui.booking.domain.BookingId;

import java.util.List;
import java.util.Optional;

public interface BookingRepository {

    Optional<Booking> findById(BookingId bookingId);

    List<Booking> findAll();

    Booking save(Booking booking);
}
