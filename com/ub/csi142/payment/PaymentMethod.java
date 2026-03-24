package com.ub.csi142.payment;

/**
 * Interface representing a payment method.
 * TODO: Declare the required methods: getName() and pay(double amount)
 */
public interface PaymentMethod {
    String getName();
    void pay(double amount);
    // TODO: Add method signatures
}