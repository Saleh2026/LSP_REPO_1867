package org.howard.edu.lsp.project.exception;

/**
 * Thrown when an operation violates business rules or invalidates entity state
 * (e.g., registering for a closed/canceled/full event, modifying an event after its date,
 * or providing invalid input parameters).
 *
 * @author Saleh
 */
public class InvalidOperationException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    /**
     * Constructs a new InvalidOperationException with the specified detail message.
     *
     * @param message the detail message explaining why the operation is invalid
     */
    public InvalidOperationException(String message) {
        super(message);
    }
}
