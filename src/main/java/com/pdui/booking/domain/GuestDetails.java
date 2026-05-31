package com.pdui.booking.domain;

import lombok.Value;

import java.util.Optional;

@Value
public class GuestDetails {
    String fullName;
    String email;
    String specialRequests;

    public GuestDetails(String fullName, String email, String specialRequests) {
        if (fullName == null || fullName.isBlank()) throw new IllegalArgumentException();
        if (email == null || !email.contains("@")) throw new IllegalArgumentException();

        this.fullName = fullName;
        this.email = email;
        this.specialRequests = specialRequests;
    }

    public Optional<String> getSpecialRequests() {
        return Optional.ofNullable(specialRequests);
    }
}
