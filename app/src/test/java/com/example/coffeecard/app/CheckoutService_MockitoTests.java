package com.example.coffeecard.app;

import com.example.coffeecard.domain.*;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CheckoutService_MockitoTests {

  @Test void charges_total_sends_receipt_and_accrues_points(){
    TaxService tax = mock(TaxService.class);
    PaymentGateway pay = mock(PaymentGateway.class);
    EmailSender mail = mock(EmailSender.class);

    when(tax.taxOn(Money.of(8.50))).thenReturn(Money.of(1.10));
    when(pay.charge(any(), any())).thenReturn("pmt_123");

    var policy = new PercentageLoyaltyPolicy(2.0, 1.50);
    var account = new LoyaltyAccount();
    var svc = new CheckoutService(tax, pay, mail, policy, account);

    var latte = new Product("LATTE","Latte", Money.of(4.25));
    var cart = new Cart(); cart.add(latte, 2); // subtotal 8.50

    var receipt = svc.checkout(cart, "tok_visa", "a@b.com", 0);

    verify(pay).charge(eq(Money.of(9.60)), eq("tok_visa"));
    ArgumentCaptor<Receipt> cap = ArgumentCaptor.forClass(Receipt.class);
    verify(mail).sendReceipt(eq("a@b.com"), cap.capture());
    assertEquals("$9.60", cap.getValue().total().toString());
    assertEquals(17, account.balance());
  }

  @Test void payment_failure_bubbles_up_and_no_email(){
    var tax = mock(TaxService.class);
    var pay = mock(PaymentGateway.class);
    var mail = mock(EmailSender.class);
    when(tax.taxOn(any())).thenReturn(Money.of(1));
    doThrow(new RuntimeException("DECLINED")).when(pay).charge(any(), any());

    var svc = new CheckoutService(tax, pay, mail,
      new PercentageLoyaltyPolicy(1,1), new LoyaltyAccount());

    var p = new Product("X","X", Money.of(2));
    var cart = new Cart(); cart.add(p, 1);

    assertThrows(RuntimeException.class,
      () -> svc.checkout(cart, "bad", "x@y.com", 0));
    verify(mail, never()).sendReceipt(any(), any());
  }
}
