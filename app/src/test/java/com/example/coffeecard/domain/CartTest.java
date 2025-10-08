package com.example.coffeecard.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CartTest {
    @Test void subtotal_sums_line_items(){
        var latte = new Product("LATTE","Latte", Money.of(4.25));
        var muffin = new Product("MUFF","Muffin", Money.of(3.10));
        var cart = new Cart();
        cart.add(latte, 2);
        cart.add(muffin, 1);
        assertEquals("$11.60", cart.subtotal().toString());
    }
}
