package com.example.coffeecard.app;

import com.example.coffeecard.domain.*;

import java.util.UUID;

public class CheckoutService {
    private final TaxService taxService;
    private final PaymentGateway paymentGateway;
    private final EmailSender emailSender;
    private final LoyaltyPolicy loyaltyPolicy;
    private final LoyaltyAccount loyaltyAccount;

    public CheckoutService(TaxService taxService, PaymentGateway paymentGateway, EmailSender emailSender,
                           LoyaltyPolicy policy, LoyaltyAccount account){
        this.taxService = taxService; this.paymentGateway = paymentGateway; this.emailSender = emailSender;
        this.loyaltyPolicy = policy; this.loyaltyAccount = account;
    }

    public Receipt checkout(Cart cart, String cardToken, String email, int pointsToRedeem){
        var subtotal = cart.subtotal();
        var tax = taxService.taxOn(subtotal);
        var discount = pointsToRedeem > 0 ? loyaltyAccount.redeem(loyaltyPolicy, pointsToRedeem) : Money.of(0);
        var total = subtotal.plus(tax).plus(Money.of(-discount.amount().doubleValue()));

        paymentGateway.charge(total, cardToken);
        loyaltyAccount.accrue(loyaltyPolicy.pointsEarned(subtotal));
        var receipt = new Receipt(UUID.randomUUID().toString(), subtotal, tax, discount, total);
        if(email != null && !email.isBlank()) emailSender.sendReceipt(email, receipt);
        return receipt;
    }
}
