package com.ub.csi142.payment;

/**
 * Abstract class that provides common validation logic.
 * TODO: Declare the abstract class and its fields/methods.
 */
public abstract class AbstractPaymentValidator {
    protected double maxTransactionLimit;

    public AbstractPaymentValidator(double maxTransactionLimit) {
        this.maxTransactionLimit = maxTransactionLimit;
    }

    public boolean validateAmount(double amount) {
        return amount <= maxTransactionLimit;
    }

    public abstract void process(double amount);



    // TODO: Constructor that sets maxTransactionLimit

    // TODO: Concrete method validateAmount(double amount) returning amount <= maxTransactionLimit

    // TODO: Abstract method process(double amount)
}