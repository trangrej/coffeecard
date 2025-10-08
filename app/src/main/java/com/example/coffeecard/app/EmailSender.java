package com.example.coffeecard.app;

public interface EmailSender {
    void sendReceipt(String to, Receipt receipt);
}
