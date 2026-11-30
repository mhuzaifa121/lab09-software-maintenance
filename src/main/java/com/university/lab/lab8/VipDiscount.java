package com.university.lab.lab8;

/** Discount rule for VIP customers. Real impl might read rates from a database. */
public interface VipDiscount {
    double apply(double subtotal);
}
