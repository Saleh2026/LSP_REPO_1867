# Question 2 — Design Explanation, Justification, and Requirements Evolution


## Part C — Design Explanation and Justification


### 1. Design Patterns Identified and Demonstrated
The refactored implementation combines two design patterns:
- **Factory Method Pattern** (`Document`, `PdfDocument`, `WordDocument`, `TextDocument`, `DocumentGenerator`, `PdfDocumentGenerator`, `WordDocumentGenerator`, `TextDocumentGenerator`):
  - `Document` is the Product interface declaring `generate()`.
  - `DocumentGenerator` is the abstract Creator declaring the factory method `protected abstract Document createDocument()` and the template workflow `generateDocument()`.
  - Each concrete creator (`PdfDocumentGenerator`, `WordDocumentGenerator`, `TextDocumentGenerator`) overrides `createDocument()` to instantiate its corresponding concrete `Document` without conditional logic.
- **Singleton Pattern** (`DocumentRegistry`):
  - `DocumentRegistry` uses a `private` constructor, a single `private static final DocumentRegistry INSTANCE`, and a `public static DocumentRegistry getInstance()` accessor so that only one registry instance can ever exist application-wide.


### 2. Justification of Design Choices
In the original `DocumentGenerator`, every instance created its own `new DocumentRegistry()`, causing `generator1` and `generator2` to track separate counts (2 and 1 instead of 3 and 3), and `generate(String type)` relied on `if / else if` conditionals. Using **Factory Method** decouples document instantiation from document usage and eliminates type-checking conditionals, allowing new formats to be added via subclasses without editing existing creators. Using **Singleton** for `DocumentRegistry` guarantees that all generator instances share a single thread-safe (`synchronized`) counter.


### 3. How the Patterns Work Together
`DocumentGenerator.generateDocument()` acts as the bridge between both patterns: it calls the polymorphic `createDocument()` factory method to obtain a `Document`, invokes `document.generate()`, and only if generation succeeds does it call `DocumentRegistry.getInstance().recordDocument()`. Consequently, every concrete creator automatically updates the exact same application-wide registry without duplicating counting logic.


## Part D — Requirements Evolution (Adding HTML and CSV)
To add **HTML** and **CSV** document formats while continuing to share the same `DocumentRegistry`:
1. **Add two new Concrete Product classes** implementing `Document`:
   - `HtmlDocument` implementing `generate()` (returning `"Generating HTML document"`).
   - `CsvDocument` implementing `generate()` (returning `"Generating CSV document"`).
2. **Add two new Concrete Creator subclasses** extending `DocumentGenerator`:
   - `HtmlDocumentGenerator` overriding `createDocument()` to return `new HtmlDocument()`.
   - `CsvDocumentGenerator` overriding `createDocument()` to return `new CsvDocument()`.
3. **Unchanged components**:
   - `Document`, `DocumentGenerator`, `DocumentRegistry`, `PdfDocumentGenerator`, `WordDocumentGenerator`, and `TextDocumentGenerator` require **no modifications**. Because `HtmlDocumentGenerator` and `CsvDocumentGenerator` inherit `generateDocument()` from `DocumentGenerator`, they automatically record to `DocumentRegistry.getInstance()`.
