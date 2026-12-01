package org.howard.edu.lsp.project.model;

/**
 * Represents the status of an attendee's registration for an event.
 *
 * @author Saleh
 */
public enum RegistrationStatus {
    /** Registration is currently active and counts toward event capacity. */
    ACTIVE,
    /** Registration has been canceled and no longer counts toward event capacity. */
    CANCELED
}
