package com.ub.csi142.payment;

/**
 * Concrete class for cash payments.
 * TODO: Implement the PaymentMethod interface.
 */
public class CashPayment implements PaymentMethod/* TODO: implements PaymentMethod */ {

    @Override
    public String getName() {
        return "Cash";
    }
    @Override
    public void pay(double amount) {
        System.out.println("Processing cash payment of P" + amount + ".");
    }

    // TODO: Override getName() to return "Cash"

    // TODO: Override pay(double amount) to print: "Processing cash payment of P[amount]."
}