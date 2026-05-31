package com.pdui.booking.domain;

import lombok.Value;

import java.time.LocalDate;
import java.util.Objects;

import static java.time.temporal.ChronoUnit.*;

@Value
public class DateRange {
    LocalDate from;
    LocalDate to;

    public DateRange(LocalDate from, LocalDate to) {
        Objects.requireNonNull(from);
        Objects.requireNonNull(to);
        if (from.isAfter(to)) throw new IllegalArgumentException("to must be after from");

        this.from = from;
        this.to = to;
    }

    public long nights() { return DAYS.between(from, to); }
}
