package org.howard.edu.lsp.finalexam.question2;

/**
 * Concrete Creator responsible for instantiating Word documents.
 *
 * @author Saleh
 */
public class WordDocumentGenerator extends DocumentGenerator {

    /**
     * Creates a new WordDocument instance.
     *
     * @return a WordDocument
     */
    @Override
    protected Document createDocument() {
        return new WordDocument();
    }
}
