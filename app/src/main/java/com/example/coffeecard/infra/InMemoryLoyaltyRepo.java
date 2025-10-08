package com.example.coffeecard.infra;

import com.example.coffeecard.domain.LoyaltyAccount;
import java.util.HashMap;
import java.util.Map;

public class InMemoryLoyaltyRepo {
    private final Map<String, LoyaltyAccount> byEmail = new HashMap<>();
    public LoyaltyAccount getOrCreate(String email){
        return byEmail.computeIfAbsent(email, k -> new LoyaltyAccount());
    }
}
