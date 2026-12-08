package org.howard.edu.lsp.finalexam.question1;

/**
 * Concrete payment strategy for processing Credit Card tuition payments.
 *
 * @author Saleh
 */
public class CreditCardPayment implements PaymentStrategy {

    /**
     * Processes a Credit Card payment for the given amount.
     *
     * @param amount the payment amount
     * @return the Credit Card payment confirmation message
     */
    @Override
    public String processPayment(double amount) {
        return "Credit Card payment: $" + amount;
    }
}
