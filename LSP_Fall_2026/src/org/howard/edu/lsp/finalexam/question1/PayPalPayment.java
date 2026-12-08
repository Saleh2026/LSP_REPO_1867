package org.howard.edu.lsp.finalexam.question1;

/**
 * Concrete payment strategy for processing PayPal tuition payments.
 *
 * @author Saleh
 */
public class PayPalPayment implements PaymentStrategy {

    /**
     * Processes a PayPal payment for the given amount.
     *
     * @param amount the payment amount
     * @return the PayPal payment confirmation message
     */
    @Override
    public String processPayment(double amount) {
        return "PayPal payment: $" + amount;
    }
}
