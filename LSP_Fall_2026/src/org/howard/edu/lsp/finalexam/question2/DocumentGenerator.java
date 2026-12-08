package org.howard.edu.lsp.finalexam.question2;

/**
 * Abstract Creator defining the Factory Method pattern for document generation.
 * Delegates document instantiation to subclasses and records successful generations
 * in the shared singleton DocumentRegistry.
 *
 * @author Saleh
 */
public abstract class DocumentGenerator {

    /**
     * Factory method implemented by subclasses to instantiate a specific Document type.
     *
     * @return a new Document instance
     */
    protected abstract Document createDocument();

    /**
     * Creates and generates a document using the subclass factory method,
     * and increments the shared DocumentRegistry count upon success.
     *
     * @return the generated document message
     */
    public String generateDocument() {
        Document document = createDocument();
        String result = document.generate();
        DocumentRegistry.getInstance().recordDocument();
        return result;
    }

    /**
     * Returns the application-wide count of generated documents from the shared registry.
     *
     * @return the total generated document count
     */
    public int getDocumentCount() {
        return DocumentRegistry.getInstance().getDocumentCount();
    }
}
