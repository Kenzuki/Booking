package com.pdui.booking.controller.dto;

import com.pdui.booking.domain.Money;
import lombok.Value;

import java.math.BigDecimal;

@Value
public class MoneyDto {
    BigDecimal amount;
    String currency;

    public static MoneyDto fromDomain(Money money) {
        return new MoneyDto(money.getAmount(), money.getCurrency().getCurrencyCode());
    }
}
