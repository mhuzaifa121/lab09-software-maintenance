package com.university.lab.lab8;

import java.util.List;
import java.util.Objects;

public class OrderService {
    private final VipDiscount vipDiscount;

    public OrderService(VipDiscount vipDiscount) {
        this.vipDiscount = Objects.requireNonNull(vipDiscount, "vipDiscount must not be null");
    }

    public double calculateTotal(List<Double> prices, boolean isVip) {
        double subtotal = 0;
        for (double price : prices) {
            subtotal += price;
        }
        return isVip ? vipDiscount.apply(subtotal) : subtotal;
    }
}
