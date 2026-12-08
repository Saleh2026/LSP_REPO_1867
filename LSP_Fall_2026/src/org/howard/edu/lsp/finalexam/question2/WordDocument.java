package org.howard.edu.lsp.finalexam.question2;

/**
 * Concrete Product representing a Word document.
 *
 * @author Saleh
 */
public class WordDocument implements Document {

    /**
     * Generates a Word document message.
     *
     * @return "Generating Word document"
     */
    @Override
    public String generate() {
        return "Generating Word document";
    }
}
