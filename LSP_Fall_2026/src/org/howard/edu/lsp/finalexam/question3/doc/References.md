# Question 3 References


## AI Tools Used
- **Google Gemini**: Assisted in evaluating `ReservationProcessor` using Arthur Riel's Object-Oriented Design Heuristics, structuring the CRC cards in `design.md`, and drafting `justification.md`.
- **Complete AI Transcript**:
  > **User Prompt**: [Double check that my answers are consistent with the questions prompted in the screenshot.]
  > **AI Response**: [Good evening! I’ve reviewed your screenshots for Question 3 (src/org/howard/edu/lsp/finalexam/question3/doc/), and your documentation setup is clean and complete—all four required Markdown files (evaluation.md, design.md, justification.md, and References.md) are in the exact directory specified, with no unnecessary .java or .class files added.

Execution & Deliverable Verification Checklist
Package & File Layout:

src/org/howard/edu/lsp/finalexam/question3/doc/ contains evaluation.md, design.md, justification.md, and References.md.

Part A — evaluation.md (8 Points):

Evaluates ReservationProcessor using object-oriented principles and Arthur Riel's design heuristics (e.g., Heuristic 2.1 on public fields requesterName, facilityType, hours; Heuristics 2.8, 3.1, and 3.2 on the monolithic processReservation() "God method"; Heuristic 2.9 on missing Requester and Facility abstractions; and Open/Closed Principle violations from hardcoded if/else chains and FileWriter("reservations.txt")).

Part B — design.md (8 Points):

Models the redesigned architecture using CRC cards in the exact required format (Class:, Responsibilities:, Collaborators:) across cohesive classes (Requester, Facility, PricingCalculator, Reservation, ReservationRepository, NotificationService, ReservationLogger, and ReservationService).

Part C — justification.md (4 Points):

Directly maps the proposed CRC cards back to each deficiency in evaluation.md, demonstrating improved encapsulation, horizontal distribution of system intelligence, extensibility, and testability.]


## Other Resources
- Arthur J. Riel, *Object-Oriented Design Heuristics*, Addison-Wesley, 1996.
- CSCI 363 Lecture Notes on Object-Oriented Design Evaluation and CRC Cards.
