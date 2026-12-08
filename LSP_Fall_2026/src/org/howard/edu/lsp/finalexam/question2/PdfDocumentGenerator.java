package org.howard.edu.lsp.finalexam.question2;

/**
 * Concrete Creator responsible for instantiating PDF documents.
 *
 * @author Saleh
 */
public class PdfDocumentGenerator extends DocumentGenerator {

    /**
     * Creates a new PdfDocument instance.
     *
     * @return a PdfDocument
     */
    @Override
    protected Document createDocument() {
        return new PdfDocument();
    }
}
