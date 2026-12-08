package org.howard.edu.lsp.finalexam.question2;

/**
 * Singleton registry that maintains the application-wide count of generated documents.
 * Direct instantiation is prevented via a private constructor.
 *
 * @author Saleh
 */
public class DocumentRegistry {
    private static final DocumentRegistry INSTANCE = new DocumentRegistry();
    private int documentCount;

    /**
     * Private constructor preventing direct instantiation outside this class.
     */
    private DocumentRegistry() {
        this.documentCount = 0;
    }

    /**
     * Returns the single shared DocumentRegistry instance for the application.
     *
     * @return the singleton DocumentRegistry instance
     */
    public static DocumentRegistry getInstance() {
        return INSTANCE;
    }

    /**
     * Increments the application-wide generated document count by one.
     */
    public synchronized void recordDocument() {
        documentCount++;
    }

    /**
     * Returns the total number of documents generated across the application.
     *
     * @return the application-wide document count
     */
    public synchronized int getDocumentCount() {
        return documentCount;
    }
}
