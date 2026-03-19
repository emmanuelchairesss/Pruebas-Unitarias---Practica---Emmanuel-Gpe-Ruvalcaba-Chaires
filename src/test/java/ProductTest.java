/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    @Test
    void shouldCreateProductSuccessfully() {
        Product product = new Product("1", "Emma Sabritas", 1000, 10);

        assertEquals("1", product.getId());
        assertEquals(1000, product.getPrice());
        assertEquals(10, product.getStock());
    }

    @Test
    void shouldThrowExceptionWhenPriceIsInvalid() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Product("1", "Emma Sabritas", 0, 10);
        });
    }

    @Test
    void shouldThrowExceptionWhenStockIsNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Product("1", "Emma Sabritas", 1000, -5);
        });
    }

    @Test
    void shouldReduceStockCorrectly() {
        Product product = new Product("1", "Emma Pan", 500, 10);

        product.reduceStock(5);

        assertEquals(5, product.getStock());
    }


}

