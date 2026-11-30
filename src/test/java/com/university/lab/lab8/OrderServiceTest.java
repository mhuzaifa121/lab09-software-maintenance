package com.university.lab.lab8;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderServiceTest {

    @Test
    void calculateTotal_appliesVipDiscount_withoutTouchingDatabase() {
        // Arrange: in-memory VipDiscount (no database); flat 20.00 off the subtotal
        VipDiscount fakeDiscount = subtotal -> subtotal - 20.0;
        OrderService service = new OrderService(fakeDiscount);
        List<Double> prices = List.of(100.0, 50.0);

        // Act
        double total = service.calculateTotal(prices, true);

        // Assert: 150.0 - 20.0 = 130.0
        assertEquals(130.0, total, 0.0);
    }

    @Test
    void calculateTotal_nonVip_paysFullSubtotal() {
        OrderService service = new OrderService(subtotal -> subtotal - 20.0);

        double total = service.calculateTotal(List.of(100.0, 50.0), false);

        assertEquals(150.0, total, 0.0);
    }
}
