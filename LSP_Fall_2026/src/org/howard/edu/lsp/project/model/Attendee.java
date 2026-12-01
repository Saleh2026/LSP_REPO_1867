package org.howard.edu.lsp.project.model;

import org.howard.edu.lsp.project.exception.InvalidOperationException;

/**
 * Represents an individual eligible to register for and attend university events.
 *
 * @author Saleh
 */
public class Attendee {
    private final String attendeeId;
    private final String firstName;
    private final String lastName;
    private final String email;

    /**
     * Constructs a new Attendee with the specified identity and contact details.
     *
     * @param attendeeId the unique attendee identifier (must be non-null and non-blank)
     * @param firstName  the attendee's first name (must be non-null and non-blank)
     * @param lastName   the attendee's last name (must be non-null and non-blank)
     * @param email      the attendee's email address (must contain '@')
     * @throws InvalidOperationException if any parameter is invalid
     */
    public Attendee(String attendeeId, String firstName, String lastName, String email) {
        validateText(attendeeId, "Attendee ID");
        validateText(firstName, "First name");
        validateText(lastName, "Last name");
        validateEmail(email);

        this.attendeeId = attendeeId.trim();
        this.firstName = firstName.trim();
        this.lastName = lastName.trim();
        this.email = email.trim();
    }

    /**
     * Validates that a required text field is non-null and not blank.
     *
     * @param value     the string value to validate
     * @param fieldName the name of the field for error reporting
     * @throws InvalidOperationException if the string is null or blank
     */
    private void validateText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidOperationException(fieldName + " cannot be null or blank.");
        }
    }

    /**
     * Validates that the email address is non-null, non-blank, and contains an '@' character.
     *
     * @param email the email address to validate
     * @throws InvalidOperationException if the email format is invalid
     */
    private void validateEmail(String email) {
        if (email == null || email.trim().isEmpty() || !email.contains("@")) {
            throw new InvalidOperationException("Valid email address is required.");
        }
    }

    /**
     * Returns the unique attendee identifier.
     *
     * @return the attendee ID
     */
    public String getAttendeeId() {
        return attendeeId;
    }

    /**
     * Returns the attendee's first name.
     *
     * @return the first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Returns the attendee's last name.
     *
     * @return the last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Returns the attendee's email address.
     *
     * @return the email address
     */
    public String getEmail() {
        return email;
    }
}
