package com.example.coffeecard.app;

import com.example.coffeecard.domain.Money;

public interface PaymentGateway {
    String charge(Money amount, String cardToken);
}
