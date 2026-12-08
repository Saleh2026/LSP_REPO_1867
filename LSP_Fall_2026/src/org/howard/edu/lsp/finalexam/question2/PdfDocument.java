package org.howard.edu.lsp.finalexam.question2;

/**
 * Concrete Product representing a PDF document.
 *
 * @author Saleh
 */
public class PdfDocument implements Document {

    /**
     * Generates a PDF document message.
     *
     * @return "Generating PDF document"
     */
    @Override
    public String generate() {
        return "Generating PDF document";
    }
}
