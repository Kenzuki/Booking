package com.pdui.booking.controller.dto;

import com.pdui.booking.domain.Booking;
import lombok.Value;

import java.time.LocalDate;
import java.time.ZoneId;

@Value
public class BookingDto {
    String bookingId;
    GuestDetailsDto guest;
    RoomDto room;
    LocalDate stayFrom;
    LocalDate stayTo;
    MoneyDto total;
    String status;
    String paymentMethod;
    LocalDate confirmedAt;
    LocalDate canceledAt;
    String cancellationReason;
    MoneyDto refund;

    public static BookingDto fromDomain(Booking booking) {
        return new BookingDto(
                booking.getId().getValue().toString(),
                new GuestDetailsDto(
                        booking.getGuest().getFullName(),
                        booking.getGuest().getEmail(),
                        booking.getGuest().getSpecialRequests().orElse(null)),
                new RoomDto(
                        booking.getRoom().getType().name(),
                        MoneyDto.fromDomain(booking.getRoom().getPrice()),
                        booking.getRoom().getBedrooms(),
                        booking.getRoom().isBalcony(),
                        booking.getRoom().isKitchen()),
                booking.getStay().getFrom(),
                booking.getStay().getTo(),
                MoneyDto.fromDomain(booking.getTotal()),
                booking.getStatus().name(),
                booking.getPaymentMethod() != null ? booking.getPaymentMethod().name() : null,
                booking.getConfirmedAt() != null ?
                        LocalDate.ofInstant(booking.getConfirmedAt(), ZoneId.of("UTC"))
                        : null,
                booking.getCanceledAt() != null ?
                        LocalDate.ofInstant(booking.getCanceledAt(), ZoneId.of("UTC"))
                        : null,
                booking.getCancellationReason(),
                booking.getRefund() != null ? MoneyDto.fromDomain(booking.getRefund()) : null
        );
    }
}
