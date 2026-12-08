# Question 1 References


## AI Tools Used
- **Google Gemini**: Assisted in applying the Strategy Pattern to `PaymentProcessor`, structuring `PaymentStrategy` and its concrete implementations, writing the 9 JUnit 5 tests in `PaymentProcessorTest.java`, and drafting `answers.md`.
- **Complete AI Transcript**:
  > **User Prompt**: [Good evening Gemini, Analyze the attached screenshots to double check my execution and provide tips on how to improve.]
  > **AI Response**: [Good evening! I’ve reviewed your screenshots for Question 1 (org.howard.edu.lsp.finalexam.question1), and your execution looks solid—your package layout is clean, your Strategy Pattern implementation compiles without errors, and your JUnit view shows a solid green bar with 9/9 tests passing (0 errors, 0 failures).

Execution Verification Checklist
Package & File Layout:

src/org/howard/edu/lsp/finalexam/question1/ contains PaymentStrategy.java, CreditCardPayment.java, PayPalPayment.java, BankTransferPayment.java, PaymentProcessor.java, and PaymentProcessorTest.java.

src/org/howard/edu/lsp/finalexam/question1/doc/ contains both answers.md and References.md.

Required Public API & Behavior:

PaymentProcessor exposes the exact required constructor and methods (PaymentProcessor(), setPaymentType(String), and processPayment(double)).

processPayment(double) contains zero payment-type if/else conditionals and throws IllegalStateException when called before setPaymentType().

setPaymentType(String) handles case-insensitive "CREDIT", "PAYPAL", and "BANK" and throws IllegalArgumentException("Unsupported payment type") for invalid inputs.

JUnit 5 Execution:

All 9 predefined test methods in PaymentProcessorTest pass with meaningful assertions and no modifications to the supplied method signatures.


Consider Adding a registerStrategy Method for Stronger Open/Closed Extensibility:

Right now, PaymentProcessor() registers "CREDIT", "PAYPAL", and "BANK" in its constructor map. Adding a public void registerStrategy(String paymentType, PaymentStrategy strategy) (or setPaymentStrategy(PaymentStrategy)) lets future payment methods like Apple Pay or Google Pay be plugged in without even touching PaymentProcessor—a nice detail to highlight in answers.md if you include it.

Trim Whitespace in setPaymentType:

In setPaymentType(String paymentType), calling paymentType.trim().toUpperCase(Locale.ROOT) protects against accidental leading/trailing spaces (e.g., " credit "), while still rejecting null and unsupported strings.

Verify References.md Completeness (Mandatory 10-Point Requirement):

Make sure question1/doc/References.md includes either a working shareable link to your AI conversation or the complete prompt/response transcript, along with any Oracle/JUnit URLs you consulted.

Double-Check Git Staging:

Before clicking Commit and Push..., confirm that only .java and .md files are in Staged Changes (no .class, bin/, .project, or .classpath files).]


## Internet & Other Resources
- Oracle Java SE 17/21 `Map` API: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Map.html
- JUnit 5 User Guide: https://junit.org/junit5/docs/current/user-guide/
- CSCI 363 Lecture Notes on the Strategy Design Pattern.
