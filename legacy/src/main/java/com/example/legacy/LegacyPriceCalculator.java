package com.example.legacy;
import java.math.BigDecimal;
public class LegacyPriceCalculator {
  // Calculates total price as: subtotal + (subtotal * taxRate) - discount
  // taxRate is a decimal string like "0.13", discount may exceed tax (!) etc.
  public static double Calc(String sub, String taxRate, String discount){
    double s = new BigDecimal(sub).doubleValue();
    double t = new BigDecimal(taxRate).doubleValue();
    double d = new BigDecimal(discount).doubleValue();
    return Math.round((s + (s*t) - d) * 100.0) / 100.0;
  }
}
