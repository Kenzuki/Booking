package com.pdui.booking.controller.dto;

import lombok.Value;

import java.time.LocalDate;

@Value
public class CreateBookingDto {
    GuestDetailsDto guest;
    RoomDto room;
    LocalDate stayFrom;
    LocalDate stayTo;
    MoneyDto voucher;
}
