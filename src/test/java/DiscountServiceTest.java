/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DiscountServiceTest {

    @Test
    void shouldApply15PercentDiscountWhenGreaterThan10000() {
        DiscountService discountService = new DiscountService();

        double result = discountService.applyDiscount(20000);

        assertEquals(17000, result);
    }

    @Test
    void shouldApply10PercentDiscountWhenGreaterThan5000() {
        DiscountService discountService = new DiscountService();

        double result = discountService.applyDiscount(6000);

        assertEquals(5400, result);
    }

    @Test
    void shouldNotApplyDiscountWhenLessOrEqualTo5000() {
        DiscountService discountService = new DiscountService();

        double result = discountService.applyDiscount(5000);

        assertEquals(5000, result);
    }
}