package org.howard.edu.lsp.project.model;

import java.time.LocalDateTime;
import org.howard.edu.lsp.project.exception.InvalidOperationException;

/**
 * Represents a registration associating exactly one Attendee with exactly one Event.
 * Tracks registration identifier, timestamp, and status (ACTIVE or CANCELED).
 *
 * @author Saleh
 */
public class Registration {
    private final String registrationId;
    private final Attendee attendee;
    private final Event event;
    private final LocalDateTime timestamp;
    private RegistrationStatus status;

    /**
     * Constructs an active Registration for the specified attendee and event.
     *
     * @param registrationId the unique registration identifier
     * @param attendee       the registered attendee (non-null)
     * @param event          the event being registered for (non-null)
     * @param timestamp      the timestamp when the registration occurred (non-null)
     * @throws InvalidOperationException if any required argument is null or blank
     */
    public Registration(String registrationId, Attendee attendee, Event event, LocalDateTime timestamp) {
        if (registrationId == null || registrationId.trim().isEmpty()) {
            throw new InvalidOperationException("Registration ID cannot be null or blank.");
        }
        if (attendee == null) {
            throw new InvalidOperationException("Attendee cannot be null.");
        }
        if (event == null) {
            throw new InvalidOperationException("Event cannot be null.");
        }
        if (timestamp == null) {
            throw new InvalidOperationException("Registration timestamp cannot be null.");
        }
        this.registrationId = registrationId.trim();
        this.attendee = attendee;
        this.event = event;
        this.timestamp = timestamp;
        this.status = RegistrationStatus.ACTIVE;
    }

    /**
     * Returns the unique registration identifier.
     *
     * @return the registration ID
     */
    public String getRegistrationId() {
        return registrationId;
    }

    /**
     * Returns the attendee associated with this registration.
     *
     * @return the Attendee object
     */
    public Attendee getAttendee() {
        return attendee;
    }

    /**
     * Returns the event associated with this registration.
     *
     * @return the Event object
     */
    public Event getEvent() {
        return event;
    }

    /**
     * Returns the timestamp when this registration was created.
     *
     * @return the registration timestamp
     */
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    /**
     * Returns the current status of this registration (ACTIVE or CANCELED).
     *
     * @return the registration status
     */
    public RegistrationStatus getStatus() {
        return status;
    }

    /**
     * Cancels this registration by setting its status to CANCELED.
     *
     * @throws InvalidOperationException if the registration is already canceled
     */
    public void cancel() {
        if (this.status == RegistrationStatus.CANCELED) {
            throw new InvalidOperationException("Registration " + registrationId + " is already canceled.");
        }
        this.status = RegistrationStatus.CANCELED;
    }
}
