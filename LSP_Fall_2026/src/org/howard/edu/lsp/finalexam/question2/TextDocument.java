package org.howard.edu.lsp.finalexam.question2;

/**
 * Concrete Product representing a Text document.
 *
 * @author Saleh
 */
public class TextDocument implements Document {

    /**
     * Generates a Text document message.
     *
     * @return "Generating Text document"
     */
    @Override
    public String generate() {
        return "Generating Text document";
    }
}
