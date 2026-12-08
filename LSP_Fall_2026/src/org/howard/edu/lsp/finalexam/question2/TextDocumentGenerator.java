package org.howard.edu.lsp.finalexam.question2;

/**
 * Concrete Creator responsible for instantiating Text documents.
 *
 * @author Saleh
 */
public class TextDocumentGenerator extends DocumentGenerator {

    /**
     * Creates a new TextDocument instance.
     *
     * @return a TextDocument
     */
    @Override
    protected Document createDocument() {
        return new TextDocument();
    }
}
