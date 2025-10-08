package com.example.coffeecard.infra;

import com.example.coffeecard.domain.Product;
import java.util.*;

public class InMemoryProductCatalog {
    private final Map<String, Product> data = new HashMap<>();
    public void put(Product p){ data.put(p.sku(), p); }
    public Optional<Product> find(String sku){ return Optional.ofNullable(data.get(sku)); }
}
