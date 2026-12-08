# Part C — Justification of Proposed Design


The proposed CRC-based design directly resolves every deficiency identified in Part A:


1. **Enforces Encapsulation and Data Hiding**: By separating `Requester` and `Facility` into dedicated classes that own and validate their private fields, external classes can no longer corrupt state or bypass invariants (satisfying Arthur Riel's Heuristic 2.1 and 2.9).
2. **Eliminates the God Class**: Instead of `ReservationProcessor` performing six unrelated tasks, system intelligence is distributed horizontally across cohesive collaborators: `PricingCalculator` handles cost computation, `ReservationRepository` handles persistence, `NotificationService` handles confirmations, `ReservationLogger` handles audit logs, and `ReservationService` coordinates the workflow (satisfying Heuristics 2.8, 3.1, and 3.2).
3. **Supports Extensibility Without Modification**: Because pricing rules reside in `Facility`, `Requester`, and `PricingCalculator`—and storage/messaging sit behind `ReservationRepository` and `NotificationService` abstractions—new facility types, discount tiers, database storage, or SMS notifications can be added without modifying unrelated classes.
4. **Improves Testability**: `PricingCalculator` can be unit-tested independently of file I/O (`ReservationRepository`) and console/email output (`NotificationService`).
