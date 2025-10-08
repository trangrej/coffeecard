package com.example.coffeecard.domain;

public class Product {
    private final String sku; private final String name; private final Money price;
    public Product(String sku, String name, Money price){ this.sku=sku; this.name=name; this.price=price; }
    public Money price(){ return price; }
    public String sku(){ return sku; }
    public String name(){ return name; }
}
