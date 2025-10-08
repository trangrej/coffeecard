package com.example.coffeecard.legacy;

import com.example.legacy.LegacyPriceCalculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LegacyPriceCalculatorCharacterizationTest {
  @Test void known_behaviors_are_documented(){
    assertEquals(9.6, LegacyPriceCalculator.Calc("8.50","0.13","0.00"));
    assertEquals(8.1, LegacyPriceCalculator.Calc("8.50","0.13","1.50"));
    assertEquals(0.0, LegacyPriceCalculator.Calc("0","0.2","0"));
  }
}
