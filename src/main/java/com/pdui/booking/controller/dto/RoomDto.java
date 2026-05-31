package com.pdui.booking.controller.dto;

import lombok.Value;

@Value
public class RoomDto {
    String roomType;
    MoneyDto price;
    int bedrooms;
    boolean balcony;
    boolean kitchen;
}
