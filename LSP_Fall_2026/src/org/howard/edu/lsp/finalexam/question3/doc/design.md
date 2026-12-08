# Part B — Proposed Improved Design Using CRC Cards


Class: Requester
Responsibilities:
- Store and protect requester details (requesterName, requesterEmail, requesterType)
- Determine or provide the requester's discount rate/policy (e.g., Student 50%, Faculty 75%, Standard 100%)
- Validate requester attributes upon construction
Collaborators:
- None


Class: Facility
Responsibilities:
- Store and protect facility details (facilityName, facilityType, hourlyRate)
- Provide the base hourly rate for the facility type polymorphically or via encapsulation
- Validate facility attributes upon construction
Collaborators:
- None


Class: PricingCalculator
Responsibilities:
- Calculate the total reservation cost using the facility's hourly rate, reserved hours, and requester's discount multiplier
Collaborators:
- Facility
- Requester


Class: Reservation
Responsibilities:
- Represent a confirmed reservation associating a Requester, a Facility, reserved hours, total cost, and timestamp
- Provide formatted reservation summary details
Collaborators:
- Requester
- Facility


Class: ReservationRepository
Responsibilities:
- Define the persistence contract and save Reservation records to storage (e.g., FileReservationRepository writing to reservations.txt)
Collaborators:
- Reservation


Class: NotificationService
Responsibilities:
- Define the notification contract and send reservation confirmation messages to the requester's email
Collaborators:
- Requester
- Reservation


Class: ReservationLogger
Responsibilities:
- Log timestamped reservation processing events
Collaborators:
- Reservation


Class: ReservationService
Responsibilities:
- Coordinate the end-to-end reservation workflow by delegating cost calculation, persistence, confirmation notification, and logging to specialized collaborators
Collaborators:
- Requester
- Facility
- PricingCalculator
- Reservation
- ReservationRepository
- NotificationService
- ReservationLogger
