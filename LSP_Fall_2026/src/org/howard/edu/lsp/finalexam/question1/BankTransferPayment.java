package org.howard.edu.lsp.finalexam.question1;

/**
 * Concrete payment strategy for processing Bank Transfer tuition payments.
 *
 * @author Saleh
 */
public class BankTransferPayment implements PaymentStrategy {

    /**
     * Processes a Bank Transfer payment for the given amount.
     *
     * @param amount the payment amount
     * @return the Bank Transfer payment confirmation message
     */
    @Override
    public String processPayment(double amount) {
        return "Bank Transfer payment: $" + amount;
    }
}
