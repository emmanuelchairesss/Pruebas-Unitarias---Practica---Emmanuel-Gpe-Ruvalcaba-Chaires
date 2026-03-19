/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {

    @Test
    void shouldCalculateTotalCorrectly() {
        Product product = new Product("1", "Emmaaaa Producto", 1000, 10);
        OrderItem item = new OrderItem(product, 2);

        Order order = new Order("Order Emma 1");
        order.addItem(item);

        double total = order.calculateTotal();

        assertEquals(2000.0, total);
    }

    @Test
    void shouldMarkOrderAsPaid() {
        Order order = new Order("Order Emma 1");

        order.markAsPaid();

        assertTrue(order.isPaid());
    }

    @Test
    void shouldThrowExceptionWhenIdIsBlank() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Order("");
        });
    }
}
