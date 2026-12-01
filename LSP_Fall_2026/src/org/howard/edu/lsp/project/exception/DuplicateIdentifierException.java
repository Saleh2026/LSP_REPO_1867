package org.howard.edu.lsp.project.exception;

/**
 * Thrown when attempting to create an entity (such as an Event or Attendee)
 * with an identifier that already exists in the system.
 *
 * @author Saleh
 */
public class DuplicateIdentifierException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    /**
     * Constructs a new DuplicateIdentifierException with the specified detail message.
     *
     * @param message the detail message explaining the duplicate identifier
     */
    public DuplicateIdentifierException(String message) {
        super(message);
    }
}
