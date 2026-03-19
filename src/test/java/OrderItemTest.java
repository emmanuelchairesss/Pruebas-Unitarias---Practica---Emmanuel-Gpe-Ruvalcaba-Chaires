/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderItemTest {

    @Test
    void shouldCalculateSubtotalCorrectly() {
        Product product = new Product("1", "Producto Emma", 100, 10);
        OrderItem item = new OrderItem(product, 3);

        double subtotal = item.getSubtotal();

        assertEquals(300, subtotal);
    }

    @Test
    void shouldThrowExceptionWhenProductIsNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new OrderItem(null, 2);
        });
    }

    @Test
    void shouldThrowExceptionWhenQuantityIsInvalid() {
        Product product = new Product("1", "Producto Emma", 100, 10);

        assertThrows(IllegalArgumentException.class, () -> {
            new OrderItem(product, 0);
        });
    }
}