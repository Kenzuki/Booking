package com.pdui.booking.domain;

import lombok.Value;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

@Value
public class BookingDetails {
    GuestDetails guest;
    Room room;
    DateRange stay;
    @Nullable Money voucher;

    public Optional<Money> getVoucher() {
        return Optional.ofNullable(voucher);
    }
}
