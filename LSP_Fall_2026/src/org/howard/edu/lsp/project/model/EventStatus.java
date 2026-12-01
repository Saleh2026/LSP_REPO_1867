package org.howard.edu.lsp.project.model;

/**
 * Represents the lifecycle status of a university-sponsored event.
 *
 * @author Saleh
 */
public enum EventStatus {
    /** Event is open and accepting attendee registrations. */
    OPEN,
    /** Event is closed and no longer accepting new registrations. */
    CLOSED,
    /** Event has been canceled. */
    CANCELED
}
