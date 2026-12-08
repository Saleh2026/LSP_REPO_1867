# Part A — Object-Oriented Design Evaluation of `ReservationProcessor`


The provided `ReservationProcessor` class exhibits several significant object-oriented design deficiencies that violate encapsulation, the Single Responsibility Principle (SRP), the Open/Closed Principle (OCP), and **Arthur Riel's Object-Oriented Design Heuristics**:


1. **Violation of Information Hiding (Public Data Members)**:
   - All six fields (`requesterName`, `requesterEmail`, `facilityName`, `facilityType`, `requesterType`, `hours`) are declared `public`, and there is no constructor or validation logic.
   - This violates **Arthur Riel's Heuristic 2.1 ("All data should be hidden within its class")**. External callers can directly assign invalid values (such as negative `hours` or `null` facility types) at any time, preventing the class from enforcing its own invariants.


2. **"God Class" / Monolithic Responsibilities and Low Cohesion**:
   - `ReservationProcessor` and its single `processReservation()` method bundle six distinct responsibilities: storing requester data, storing facility data, calculating pricing and discounts, formatting console output, persisting records to `"reservations.txt"` via `FileWriter`, and sending confirmation/logging messages.
   - This violates **Arthur Riel's Heuristic 2.8 ("A class should capture one and only one key abstraction")**, **Heuristic 3.1 ("Distribute system intelligence horizontally as uniformly as possible")**, and **Heuristic 3.2 ("Do not create god classes/objects in your system")**. Any change to pricing, file format, or notification mechanism forces edits to the same monolithic method.


3. **Failure to Keep Related Data and Behavior Together**:
   - Requester attributes (`requesterName`, `requesterEmail`, `requesterType`) and facility attributes (`facilityName`, `facilityType`) are flattened into `ReservationProcessor` instead of being modeled as dedicated `Requester` and `Facility` domain abstractions.
   - This violates **Arthur Riel's Heuristic 2.9 ("Keep related data and behavior in one place")** and leads to duplicated data and conditional branching.


4. **Hardcoded Conditional Logic Violating Open/Closed Principle**:
   - `processReservation()` uses `if / else if` chains on `facilityType` (`"CLASSROOM"`, `"CONFERENCE_ROOM"`, `"AUDITORIUM"`) and `requesterType` (`"STUDENT"`, `"FACULTY"`) to compute rates and discounts. Adding a new facility type (e.g., `"LAB"`) or requester discount tier (e.g., `"ALUMNI"`) requires modifying `processReservation()` directly instead of extending a polymorphic hierarchy.


5. **Tight Coupling to Concrete I/O and Presentation**:
   - Persistence is hardcoded to `new FileWriter("reservations.txt", true)` and output/notifications are hardcoded to `System.out.println`, violating **Heuristic 2.2** (decoupling domain logic from specific I/O and UI mechanisms) and making unit testing without side effects impossible.
