package com.pdui.booking.domain;

import lombok.Value;

@Value
public class Room {
    RoomType type;
    Money price;
    int bedrooms;
    boolean balcony;
    boolean kitchen;
}
