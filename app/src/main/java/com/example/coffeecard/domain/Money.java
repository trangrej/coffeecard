package com.example.coffeecard.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Money(BigDecimal amount) {
    public Money {
        amount = amount.setScale(2, RoundingMode.HALF_UP);
    }
    public static Money of(double d){ return new Money(BigDecimal.valueOf(d));}
    public Money plus(Money other){ return new Money(amount.add(other.amount));}
    public Money times(int qty){ return new Money(amount.multiply(BigDecimal.valueOf(qty))); }
    public int compareTo(Money other){ return amount.compareTo(other.amount); }
    @Override public String toString(){ return "$" + amount; }
}
