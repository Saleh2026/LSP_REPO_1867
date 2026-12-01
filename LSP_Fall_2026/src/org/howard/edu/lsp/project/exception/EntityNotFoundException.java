package org.howard.edu.lsp.project.exception;

/**
 * Thrown when a requested entity (Event, Attendee, or Registration) cannot be found.
 *
 * @author Saleh
 */
public class EntityNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    /**
     * Constructs a new EntityNotFoundException with the specified detail message.
     *
     * @param message the detail message explaining which entity was not found
     */
    public EntityNotFoundException(String message) {
        super(message);
    }
}
