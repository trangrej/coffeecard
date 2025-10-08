package com.example.coffeecard.domain;

public class LoyaltyAccount {
    private int balance;
    public int balance(){ return balance; }
    public void accrue(int pts){ balance += pts; }
    public Money redeem(LoyaltyPolicy policy, int pts){
        if(pts > balance) throw new IllegalArgumentException("Not enough points");
        balance -= pts;
        return policy.discountFor(pts);
    }
}
