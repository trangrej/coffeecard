package com.example.coffeecard.domain;

public interface LoyaltyPolicy {
    int pointsEarned(Money netTotal);
    Money discountFor(int availablePoints);
}
