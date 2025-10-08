package com.example.coffeecard.domain;

public class PercentageLoyaltyPolicy implements LoyaltyPolicy {
    private final double earnRate;   // points per $1
    private final double redeemRate; // $ per 100 points
    public PercentageLoyaltyPolicy(double earnRate, double redeemRate){
        this.earnRate = earnRate; this.redeemRate = redeemRate;
    }
    @Override public int pointsEarned(Money net){
        return (int)Math.floor(net.amount().doubleValue() * earnRate);
    }
    @Override public Money discountFor(int pts){
        double dollars = (pts / 100.0) * redeemRate;
        return Money.of(dollars);
    }
}
