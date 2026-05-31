package com.pdui.booking.domain;

import lombok.Value;

import java.util.Objects;
import java.util.UUID;

@Value
public class BookingId {
    UUID value;

    public BookingId(UUID value) {
        Objects.requireNonNull(value);
        this.value = value;
    }

    public static BookingId generate() {
        return new BookingId(UUID.randomUUID());
    }
}
