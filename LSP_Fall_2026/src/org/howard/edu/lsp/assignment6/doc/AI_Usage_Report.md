## 1. External References Consulted
- **JUnit 5 (Jupiter API) Documentation**:
  - https://junit.org/junit5/docs/current/user-guide/
  - **How it helped**: Referenced standard JUnit 5 assertions (`assertEquals`, `assertTrue`, `assertFalse`, `assertNotSame`, and `assertThrows`) to verify expected values, exception types, and object independence across all 47 unit test methods.
- **Oracle Java SE Platform / Module System Documentation**:
  - `Understanding Java 9+ Modular Build Path in Eclipse`: https://docs.oracle.com/en/java/javase/21/docs/specs/man/java.html
  - `java.lang.IllegalStateException`: https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/IllegalStateException.html
  - **How it helped**: Clarified why the presence of `module-info.java` enforces strict module boundaries in JavaSE-21, causing unresolved import errors when accessing external non-modular libraries like JUnit 5 placed on the build path.

## 2. AI Assistance (Google Gemini)
- **AI Tool**: Google Gemini
- **Summary of Assistance**:
  - Assisted in structuring Arrange–Act–Assert test logic for all 47 predefined `@Test` methods in `IntegerSetTest.java`.
  - Formulated meaningful assertions verifying normal cases, boundary values, empty sets, reverse differences (`complement`), non-mutation of inputs, and result independence (`assertNotSame`).
  - **Diagnosis of `module-info.java` Build Path Failure**: Identified the root cause of the unresolved `org.junit.jupiter` imports and the `Build path contains duplicate entry` error. When `module-info.java` exists in `src/`, the Java compiler treats the project as a named modular application. Under Java 21's strict module encapsulation, external libraries (such as JUnit 5) are ignored unless explicitly declared with `requires org.junit.jupiter.api;` inside `module-info.java` and placed on the Modulepath. Furthermore, adding JUnit 5 via the standard Eclipse library prompt created a duplicate container conflict between Modulepath and Classpath. Deleting the unnecessary `module-info.java` file and placing JUnit 5 strictly under Classpath returned the project to a standard classpath-based Java application, instantly resolving all imports and allowing the 47 tests to compile and run.

### AI Conversation Transcript:
> **User Prompt**:
> **User Prompt**:
> Rectify the errors encountered in the screenshot provided [Showing unresolved org.junit.jupiter imports].

> **AI Response**:
> [Diagnosed missing JUnit 5 on build path and provided quick-fix / build path configuration steps.]

> **User Prompt**:
> [Screenshot showing error: Build path contains duplicate entry: 'org.eclipse.jdt.junit.JUNIT_CONTAINER/5'].

> **AI Response**:
> [Diagnosed duplicate/misplaced JUnit container under Modulepath vs. Classpath and identified module-info.java conflicts in JavaSE-21.]

> **User Prompt**:
> Explain how the module-info.java was causing issues with me running the JUnit 5 IntegerSet Test.

> **AI Response**:
> [Provided detailed explanation of Java module boundary enforcement and how deleting module-info.java / placing JUnit 5 on Classpath resolved the issue.]