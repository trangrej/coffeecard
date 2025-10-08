package com.example.coffeecard.app;

import com.example.coffeecard.domain.*;
import com.example.coffeecard.infra.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CheckoutService_FakesTests {

  static class FixedTax implements TaxService {
    private final Money tax;
    FixedTax(double d){ this.tax = Money.of(d); }
    public Money taxOn(Money subtotal){ return tax; }
  }
  static class NoopEmail implements EmailSender { public void sendReceipt(String to, Receipt r){} }
  static class AcceptingGateway implements PaymentGateway {
    public String charge(Money amount, String tok){ return "ok"; }
  }

  @Test void end_to_end_with_fakes(){
    var catalog = new InMemoryProductCatalog();
    catalog.put(new Product("LATTE","Latte", Money.of(4.25)));

    var repo = new InMemoryLoyaltyRepo();
    var acct = repo.getOrCreate("demo@ex.com");

    var svc = new CheckoutService(new FixedTax(0.85),
      new AcceptingGateway(), new NoopEmail(),
      new PercentageLoyaltyPolicy(2.0, 1.5), acct);

    var cart = new Cart();
    catalog.find("LATTE").ifPresent(p -> cart.add(p, 2));

    var receipt = svc.checkout(cart, "tok", "demo@ex.com", 0);
    assertEquals("$9.35", receipt.total().toString());
    assertTrue(acct.balance() > 0);
  }
}
