package com.example.coffeecard.domain;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private final List<CartItem> items = new ArrayList<>();
    public void add(Product p, int qty){ items.add(new CartItem(p, qty)); }
    public Money subtotal(){
        return items.stream()
            .map(i -> i.product().price().times(i.qty()))
            .reduce(Money.of(0), Money::plus);
    }
    public List<CartItem> items(){ return List.copyOf(items); }
}
