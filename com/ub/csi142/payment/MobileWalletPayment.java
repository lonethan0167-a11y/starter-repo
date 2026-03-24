package com.ub.csi142.payment;

/**
 * Mobile wallet payment that extends AbstractPaymentValidator and implements PaymentMethod.
 * TODO: Complete the class.
 */
public class MobileWalletPayment extends AbstractPaymentValidator implements PaymentMethod {
    private String walletId;

    public MobileWalletPayment(String walletId, double maxLimit) {
        super(maxLimit);
        this.walletId = walletId;
    }

    // TODO: Constructor that takes walletId and maxLimit, and calls super(maxLimit)

    // TODO: Override getName() to return something like "Mobile Wallet (" + walletId + ")"
    @Override
    public String getName() {
        return "Mobile Wallet (" + walletId + ")";
    }

    @Override
    public void pay(double amount) {
        if (validateAmount(amount)) {
            process(amount);
        } else {
            System.out.println("Payment of P" + amount + " exceeds wallet limit.");
        }
    }
    @Override
    public void process(double amount) {
        System.out.println("Processing mobile payment of P" + amount + " from wallet " + walletId + ".");
    }   
    // TODO: Override pay(double amount): if validateAmount(amount) is true, call process(amount);
    //       else print "Payment of P[amount] exceeds wallet limit."

    // TODO: Override process(double amount) to print: "Processing mobile payment of P[amount] from wallet [walletId]."
} 