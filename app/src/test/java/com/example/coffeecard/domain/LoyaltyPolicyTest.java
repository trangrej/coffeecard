package com.example.coffeecard.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LoyaltyPolicyTest {
    @Test void earns_and_redeems(){
        var policy = new PercentageLoyaltyPolicy(2.0, 1.50); // 2 pts/$, $1.50 per 100 pts
        var acct = new LoyaltyAccount();
        acct.accrue(policy.pointsEarned(Money.of(20))); // 40 pts
        assertEquals(40, acct.balance());
        var discount = acct.redeem(policy, 0); // redeem nothing
        assertEquals("$0.00", discount.toString());
        acct.accrue(policy.pointsEarned(Money.of(30))); // +60 => 100
        var d2 = acct.redeem(policy, 100);
        assertEquals("$1.50", d2.toString());
        assertEquals(0, acct.balance());
    }
}
