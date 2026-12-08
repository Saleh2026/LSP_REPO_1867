# Question 2 References


## AI Tools Used
- **Google Gemini**: Assisted in refactoring `DocumentGenerator` and `DocumentRegistry` using the Factory Method and Singleton patterns, implementing the 5 JUnit 5 tests in `DocumentGeneratorTest.java`, and drafting `answers.md`.
- **Complete AI Transcript**:
  > **User Prompt**: [Good evening Gemini, Analyze the attached screenshots to double check my execution and provide tips on how to improve.]
  > **AI Response**: [Good evening! I’ve reviewed your screenshots for Question 2 (org.howard.edu.lsp.finalexam.question2), and your execution looks great—your package hierarchy is properly structured, your Factory Method + Singleton refactoring compiles cleanly, and your JUnit view shows a solid green bar with 5/5 tests passing (0 errors, 0 failures).

Execution Verification Checklist
Package & File Layout:

src/org/howard/edu/lsp/finalexam/question2/ contains Document.java, PdfDocument.java, WordDocument.java, TextDocument.java, DocumentRegistry.java, DocumentGenerator.java, PdfDocumentGenerator.java, WordDocumentGenerator.java, TextDocumentGenerator.java, and DocumentGeneratorTest.java.

src/org/howard/edu/lsp/finalexam/question2/doc/ contains both answers.md and References.md.

Factory Method & Polymorphism:

Document instantiation is separated into PdfDocumentGenerator, WordDocumentGenerator, and TextDocumentGenerator via createDocument(), eliminating if/else type conditionals and preserving exact generation messages ("Generating PDF document", "Generating Word document", "Generating Text document").

Shared Singleton Registry:

DocumentRegistry enforces a private constructor and exposes getInstance(), ensuring only one registry exists application-wide and all generators report the same count.

JUnit 5 Execution:

All 5 predefined tests in DocumentGeneratorTest pass, including testSharedRegistryIdentity() (assertSame) and testApplicationWideDocumentCount() (finalCount - initialCount == 3, independent of test execution order).


Guard Against Null Documents in generateDocument():

In DocumentGenerator.generateDocument(), adding a quick check (if (document == null) { throw new IllegalStateException("Document creation failed"); }) before calling document.generate() and DocumentRegistry.getInstance().recordDocument() guarantees that an unsuccessful generation can never increment the shared counter.

Verify All Three Parts of answers.md (Part C & Part D):

Double-check that question2/doc/answers.md explicitly addresses all three Part C rubric items: (1) identifying both Factory Method and Singleton, (2) justifying your design choices, and (3) explaining how the two patterns work together inside generateDocument(). Also confirm Part D names the exact new classes (HtmlDocument, HtmlDocumentGenerator, CsvDocument, CsvDocumentGenerator).

Verify References.md Completeness (Mandatory 10-Point Requirement):

Confirm question2/doc/References.md contains your full AI conversation transcript or shareable link, plus any JUnit/Java documentation URLs used.

Double-Check Git Staging:

Confirm only .java and .md files under src/org/howard/edu/lsp/finalexam/question2/ are staged and pushed (no .class or IDE metadata files).]


## Internet & Other Resources
- JUnit 5 User Guide (`assertSame`, `assertNotNull`, `assertEquals`): https://junit.org/junit5/docs/current/user-guide/
- CSCI 363 Lecture Notes on Factory Method and Singleton Design Patterns.
