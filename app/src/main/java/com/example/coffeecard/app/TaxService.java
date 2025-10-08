package com.example.coffeecard.app;

import com.example.coffeecard.domain.Money;

public interface TaxService {
    Money taxOn(Money subtotal);
}
