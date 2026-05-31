package com.pdui.booking.domain;

import lombok.Getter;
import org.jspecify.annotations.Nullable;

import java.time.Instant;

@Getter
public final class Booking {
    private final BookingId id;
    private final GuestDetails guest;
    private final Room room;
    private final DateRange stay;
    private final Money total;
    private BookingStatus status;
    @Nullable private PaymentMethod paymentMethod;
    @Nullable private Instant confirmedAt;
    @Nullable private Instant canceledAt;
    @Nullable private String cancellationReason;
    @Nullable private Money refund;

    public Booking(BookingId id, GuestDetails guest, Room room, DateRange stay, Money total) {
        this.id = id;
        this.guest = guest;
        this.room = room;
        this.stay = stay;
        this.total = total;
        this.status = BookingStatus.PENDING;
    }

    public void confirm(PaymentMethod paymentMethod) {
        switch (status) {
            case PENDING -> {
                this.status = BookingStatus.CONFIRMED;
                this.paymentMethod = paymentMethod;
                this.confirmedAt = Instant.now();
            }
            case CONFIRMED -> throw new IllegalStateException("already confirmed");
            case CANCELED -> throw new IllegalStateException("cancelled, cannot confirm");
            case CHECKED_IN -> throw new IllegalStateException("already checked in");
        }
    }

    public void cancel(String reason) {
        switch (status) {
            case PENDING -> {
                this.status = BookingStatus.CANCELED;
                this.cancellationReason = reason;
                this.canceledAt = Instant.now();
            }
            case CONFIRMED -> {
                this.status = BookingStatus.CANCELED;
                this.cancellationReason = reason;
                this.canceledAt = Instant.now();
                this.refund = computeRefund();
            }
            case CHECKED_IN -> throw new IllegalStateException("already checked in");
        }
    }

    private Money computeRefund() { return total; }
}
