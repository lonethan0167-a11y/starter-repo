package com.ub.csi142.app;

import com.ub.csi142.payment.PaymentMethod;
import com.ub.csi142.payment.CashPayment;
import com.ub.csi142.payment.MobileWalletPayment;

/**
 * Main application to demonstrate polymorphism.
 * TODO: Create an array/list of PaymentMethod objects and call their methods.
 */
public class MainApp {
    public static void main(String[] args) {

        CashPayment cash = new CashPayment();
        MobileWalletPayment wallet1 = new MobileWalletPayment("GCash", 5000);
        MobileWalletPayment wallet2 = new MobileWalletPayment("PayMaya", 3000);
        PaymentMethod[] payments = {cash, wallet1, wallet2};
        double[] amounts = {1500, 6000, 2500};
        for (int i = 0; i < payments.length; i++) {
            System.out.println("Payment Method: " + payments[i].getName());
            payments[i].pay(amounts[i]);
            System.out.println();
        }

        
        // TODO: Create at least one CashPayment and two MobileWalletPayment objects
        //       (with different wallet IDs and limits).
        // TODO: Store them in an array or list of type PaymentMethod.
        // TODO: Loop through them and call getName() and pay() with different amounts.
    }
}