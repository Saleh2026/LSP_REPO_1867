package org.howard.edu.lsp.finalexam.question1;

/**
 * Strategy interface defining the contract for processing a tuition payment.
 *
 * @author Saleh
 */
public interface PaymentStrategy {

    /**
     * Processes a payment for the specified amount and returns a confirmation message.
     *
     * @param amount the payment amount
     * @return the formatted payment confirmation message
     */
    String processPayment(double amount);
}
