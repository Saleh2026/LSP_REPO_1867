```markdown
# Howard University Event Registration System (CSCI 363 Capstone Project)


## Overview
This Java application automates campus event management and attendee registration for Howard University Student Affairs. It enforces unique event and attendee identifiers, event capacity limits, lifecycle states (`OPEN`, `CLOSED`, `CANCELED`), and registration cancellation with capacity restoration.


## Project Structure
- `src/org/howard/edu/lsp/project/model/` — Domain entities (`Event`, `Attendee`, `Registration`) and status enums (`EventStatus`, `RegistrationStatus`).
- `src/org/howard/edu/lsp/project/exception/` — Custom runtime exceptions (`DuplicateIdentifierException`, `EntityNotFoundException`, `InvalidOperationException`).
- `src/org/howard/edu/lsp/project/service/` — `EventRegistrationService` coordinating all 11 functional requirements and business rules.
- `test/org/howard/edu/lsp/project/` — JUnit 5 test suite (`EventRegistrationServiceTest.java`) verifying normal flows, boundary conditions, and exception handling.


## How to Run the Application (JUnit 5 Tests in Eclipse)
1. Open the project in **Eclipse IDE** with **Java 17+** and **JUnit 5** configured on the project **Classpath**.
2. Ensure both `src/` and `test/` are configured as Eclipse source folders.
3. In **Package Explorer**, expand `test` $\rightarrow$ `org.howard.edu.lsp.project`.
4. Right-click `EventRegistrationServiceTest.java` $\rightarrow$ **Run As** $\rightarrow$ **JUnit Test**.
5. Verify all **19/19** JUnit 5 tests pass with a green bar.
