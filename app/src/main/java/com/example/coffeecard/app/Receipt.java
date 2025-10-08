package com.example.coffeecard.app;

import com.example.coffeecard.domain.Money;

public record Receipt(String orderId, Money subtotal, Money tax, Money discount, Money total){}
