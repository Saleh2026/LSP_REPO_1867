package org.howard.edu.lsp.finalexam.question2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 test suite for DocumentGenerator and DocumentRegistry.
 *
 * @author Saleh
 */
public class DocumentGeneratorTest {

    /** Verifies generating PDF produces the expected message. */
    @Test
    void testPDFGeneration() {
        DocumentGenerator generator = new PdfDocumentGenerator();
        String result = generator.generateDocument();
        assertEquals("Generating PDF document", result);
    }

    /** Verifies generating Word produces the expected message. */
    @Test
    void testWordGeneration() {
        DocumentGenerator generator = new WordDocumentGenerator();
        String result = generator.generateDocument();
        assertEquals("Generating Word document", result);
    }

    /** Verifies generating Text produces the expected message. */
    @Test
    void testTextGeneration() {
        DocumentGenerator generator = new TextDocumentGenerator();
        String result = generator.generateDocument();
        assertEquals("Generating Text document", result);
    }

    /** Verifies repeated requests for the registry return the same object. */
    @Test
    void testSharedRegistryIdentity() {
        DocumentRegistry registry1 = DocumentRegistry.getInstance();
        DocumentRegistry registry2 = DocumentRegistry.getInstance();
        assertNotNull(registry1);
        assertSame(registry1, registry2);
    }

    /** Verifies three documents through different generators increment
     * the shared count by exactly three. Do not assume initial count zero. */
    @Test
    void testApplicationWideDocumentCount() {
        DocumentGenerator pdfGen = new PdfDocumentGenerator();
        DocumentGenerator wordGen = new WordDocumentGenerator();
        DocumentGenerator textGen = new TextDocumentGenerator();

        int initialCount = DocumentRegistry.getInstance().getDocumentCount();
        pdfGen.generateDocument();
        wordGen.generateDocument();
        textGen.generateDocument();
        int finalCount = DocumentRegistry.getInstance().getDocumentCount();

        assertEquals(3, finalCount - initialCount);
        assertEquals(finalCount, pdfGen.getDocumentCount());
        assertEquals(finalCount, wordGen.getDocumentCount());
        assertEquals(finalCount, textGen.getDocumentCount());
    }
}
