/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaxServiceTest {

   @Test
void shouldApplyTaxCorrectly() {
    TaxService taxService = new TaxService();

    double result = taxService.applyTax(100);

    assertEquals(116, result, 0.001);
}

    @Test
    void shouldApplyTaxToZeroAmount() {
        TaxService taxService = new TaxService();

        double result = taxService.applyTax(0);

        assertEquals(0, result);
    }

    @Test
    void shouldApplyTaxToLargeAmount() {
        TaxService taxService = new TaxService();

        double result = taxService.applyTax(10000);

        assertEquals(11600, result);
    }
}