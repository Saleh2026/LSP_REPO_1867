# Question 1 — Design Explanation, Justification, and Requirements Evolution


## Part C — Design Explanation and Justification


### A. Pattern Identification
The refactored implementation uses the **Strategy Pattern**.
- **Strategy Interface (`PaymentStrategy`)**: Declares the `processPayment(double amount)` operation shared by all payment methods.
- **Concrete Strategies (`CreditCardPayment`, `PayPalPayment`, `BankTransferPayment`)**: Each class encapsulates a single payment-processing behavior and returns its exact formatted confirmation string.
- **Context (`PaymentProcessor`)**: Maintains a reference to a `PaymentStrategy` (`currentStrategy`), delegates `processPayment(double amount)` directly to `currentStrategy.processPayment(amount)`, and allows the client to switch strategies at runtime via `setPaymentType(String paymentType)`.


### B. Design Justification
The Strategy Pattern was selected because the original `PaymentProcessor.processPayment()` method violated the Open/Closed Principle by hardcoding `if / else if` branches for `"CREDIT"`, `"PAYPAL"`, and `"BANK"`. By encapsulating each payment algorithm in its own class behind `PaymentStrategy`, `processPayment(double amount)` contains zero payment-type conditional logic and simply delegates to `currentStrategy`. Furthermore, storing the strategies in a lookup `Map<String, PaymentStrategy>` inside `PaymentProcessor` allows a single `PaymentProcessor` instance to switch seamlessly between Credit Card, PayPal, and Bank Transfer at runtime without instantiating a new processor, while keeping each payment method isolated and independently testable.


## Part D — Requirements Evolution (Adding Apple Pay and Google Pay)
To support **Apple Pay** and **Google Pay** in the refactored design:
1. **Add two new Concrete Strategy classes** implementing `PaymentStrategy`:
   - `ApplePayPayment` implementing `processPayment(double amount)` (e.g., returning `"Apple Pay payment: $" + amount`).
   - `GooglePayPayment` implementing `processPayment(double amount)` (e.g., returning `"Google Pay payment: $" + amount`).
2. **Register the new strategies in `PaymentProcessor`**:
   - In `PaymentProcessor()` constructor, add two entries to the `strategies` map:
     `strategies.put("APPLE_PAY", new ApplePayPayment());` and `strategies.put("GOOGLE_PAY", new GooglePayPayment());` (or the agreed type keys).
3. **Unchanged components**:
   - `PaymentStrategy`, `CreditCardPayment`, `PayPalPayment`, `BankTransferPayment`, and `PaymentProcessor.processPayment(double amount)` require **zero modifications**
