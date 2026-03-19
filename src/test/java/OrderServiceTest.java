/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package service;

import domain.*;
import external.IInventoryService;
import external.IPaymentGateway;
import repository.IOrderRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderServiceTest {

    @Test
    void shouldCheckoutSuccessfully() {

        IOrderRepository repo = mock(IOrderRepository.class);
        IPaymentGateway payment = mock(IPaymentGateway.class);
        IInventoryService inventory = mock(IInventoryService.class);
        DiscountService discount = mock(DiscountService.class);
        TaxService tax = mock(TaxService.class);

        when(discount.applyDiscount(anyDouble())).thenReturn(100.0);
        when(tax.applyTax(anyDouble())).thenReturn(116.0);
        when(payment.processPayment(anyDouble())).thenReturn(true);

        OrderService service = new OrderService(repo, payment, inventory, discount, tax);

        Order order = new Order("Orden 1 Emma");
        order.addItem(new OrderItem(new Product("1", "Emma", 100, 10), 1));

        assertTrue(service.checkout(order));
        verify(repo).save(order);
    }

    @Test
    void shouldReturnFalseWhenPaymentFails() {

        IOrderRepository repo = mock(IOrderRepository.class);
        IPaymentGateway payment = mock(IPaymentGateway.class);
        IInventoryService inventory = mock(IInventoryService.class);
        DiscountService discount = mock(DiscountService.class);
        TaxService tax = mock(TaxService.class);

        when(discount.applyDiscount(anyDouble())).thenReturn(100.0);
        when(tax.applyTax(anyDouble())).thenReturn(116.0);
        when(payment.processPayment(anyDouble())).thenReturn(false);

        OrderService service = new OrderService(repo, payment, inventory, discount, tax);

        Order order = new Order("Orden 1 Emma");
        order.addItem(new OrderItem(new Product("1", "Emma", 100, 10), 1));

        assertFalse(service.checkout(order));
        verify(repo, never()).save(any());
    }

    @Test
    void shouldThrowExceptionWhenOrderIsEmpty() {

        IOrderRepository repo = mock(IOrderRepository.class);
        IPaymentGateway payment = mock(IPaymentGateway.class);
        IInventoryService inventory = mock(IInventoryService.class);
        DiscountService discount = mock(DiscountService.class);
        TaxService tax = mock(TaxService.class);

        OrderService service = new OrderService(repo, payment, inventory, discount, tax);

        assertThrows(IllegalStateException.class,
                () -> service.checkout(new Order("Orden 1 Emma")));
    }
}
