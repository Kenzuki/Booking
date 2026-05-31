package com.pdui.booking.service;

import com.pdui.booking.domain.DateRange;
import com.pdui.booking.domain.Money;
import com.pdui.booking.domain.Room;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PricingService {

    public Money priceFor(Room room, DateRange stay) {
        return calculateRoomTotalPrice(room, stay);
    }

    private Money calculateRoomTotalPrice(Room room, DateRange stay) {
        Money roomPrice = room.getPrice();

        Money basePrice;
        switch (room.getType()) {
            case STANDARD -> basePrice = roomPrice;
            case DELUXE -> basePrice = room.isBalcony() ?
                    roomPrice.add(new Money(new BigDecimal("20"), roomPrice.getCurrency())) :
                    roomPrice;
            case SUITE -> basePrice = roomPrice.multiply(room.getBedrooms())
                    .add(room.isKitchen() ?
                            new Money(new BigDecimal("50"), roomPrice.getCurrency()) :
                            new Money(BigDecimal.ZERO, roomPrice.getCurrency()));
            default -> throw new IllegalArgumentException("Unknown room type: " + room.getType());
        }

        return basePrice.multiply((int) stay.nights());
    }

    public Money priceFor(Room room, DateRange stay, Money voucher) {
        Money total = calculateRoomTotalPrice(room, stay);
        return applyVoucher(total, voucher);
    }

    private Money applyVoucher(Money total, Money voucher) {
        BigDecimal discounted = total.getAmount().subtract(voucher.getAmount()).max(BigDecimal.ZERO);
        return new Money(discounted, total.getCurrency());
    }

}
