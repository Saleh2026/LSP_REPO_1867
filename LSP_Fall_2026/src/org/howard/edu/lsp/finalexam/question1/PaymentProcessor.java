package org.howard.edu.lsp.finalexam.question1;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Context class that delegates tuition payment processing to a configurable PaymentStrategy.
 * Supports runtime switching of payment behavior without creating a new PaymentProcessor instance.
 *
 * @author Saleh
 */
public class PaymentProcessor {
    private final Map<String, PaymentStrategy> strategies;
    private PaymentStrategy currentStrategy;

    /**
     * Constructs a PaymentProcessor with default supported payment strategies
     * (CREDIT, PAYPAL, and BANK) and no initial strategy selected.
     */
    public PaymentProcessor() {
        this.strategies = new HashMap<>();
        this.strategies.put("CREDIT", new CreditCardPayment());
        this.strategies.put("PAYPAL", new PayPalPayment());
        this.strategies.put("BANK", new BankTransferPayment());
        this.currentStrategy = null;
    }

    /**
     * Selects the active payment strategy by case-insensitive payment type name.
     *
     * @param paymentType the payment type name ("CREDIT", "PAYPAL", or "BANK")
     * @throws IllegalArgumentException if paymentType is null or unsupported
     */
    public void setPaymentType(String paymentType) {
        if (paymentType == null) {
            throw new IllegalArgumentException("Unsupported payment type");
        }
        PaymentStrategy strategy = strategies.get(paymentType.toUpperCase(Locale.ROOT));
        if (strategy == null) {
            throw new IllegalArgumentException("Unsupported payment type");
        }
        this.currentStrategy = strategy;
    }

    /**
     * Processes a payment of the specified amount using the currently selected strategy.
     *
     * @param amount the payment amount
     * @return the formatted payment confirmation message
     * @throws IllegalStateException if no payment type has been selected prior to calling this method
     */
    public String processPayment(double amount) {
        if (currentStrategy == null) {
            throw new IllegalStateException("Payment type must be selected before processing a payment.");
        }
        return currentStrategy.processPayment(amount);
    }
}
