# Interview Preparation Guide

Use these 10 predicted interview questions and structured, first-person responses to prepare for technical interviews.

---

### Q1: Can you walk me through your project?
*   **Answer**: "Yes! I built a **To-Do List Manager with Local Storage** using Core Java. The goal was to build a reliable CLI app without external framework dependencies. It follows clean architecture separation of concerns, divided into domain models, services, validation layers, custom exceptions, and a repository persistence layer. The app supports full CRUD operations, advanced filtering, and sorting using the Java Stream API. For local persistence, I implemented a custom CSV parser and formatter. To make it a strong portfolio asset, I also built a matching single-page web mock demo utilizing HTML, vanilla CSS, and browser local storage so recruiters have a live deployment link they can immediately try."

### Q2: Why did you choose CSV file storage over Java Object Serialization or JSON?
*   **Answer**: "I chose CSV because it is a human-readable, universal format. Java's default Object Serialization creates binary files that are impossible to inspect manually and highly coupled to Java class definitions; any minor change in my class could break compatibility. Using JSON in standard Java typically requires bringing in bulky external libraries like Jackson or Gson. Implementing custom CSV file handling allowed me to showcase my knowledge of Java's IO streams, `BufferedReader`/`BufferedWriter`, and write a custom CSV parsing algorithm that handles character escaping and resiliently recovers from database corruption."

### Q3: How does your application handle database corruption or malformed CSV rows?
*   **Answer**: "My `FileTaskRepository` class reads the CSV file line-by-line inside a try-catch loop. If a row is corrupted—for example, containing missing columns or invalid date formats—the parser throws an exception for that row. The repository catches the error, logs a detailed warning to standard error, appends it to a persistent log file (`logs/error.log`), and immediately proceeds to the next line. This ensures that a single bad row never crashes the entire application and the user can still access the rest of their tasks."

### Q4: How did you implement ID generation? What happens when tasks are deleted?
*   **Answer**: "I implemented a synchronized, state-aware ID generation algorithm. During service startup, the system loads all existing tasks. The `generateNextId()` method parses the IDs in memory (e.g. `T-1001`), identifies the maximum numeric suffix, and increments it by one for new tasks. This avoids ID duplication and ensures sequence continuity. Even if tasks are deleted from the middle of the database, the counter remains consistent because it relies on the maximum ID ever created that is still present, or defaults safely to `T-1001`."

### Q5: How did you implement input validation? Can you explain the custom exceptions?
*   **Answer**: "I created a utility class called `InputValidator` that executes boundary and format checks. For example, it ensures task titles are non-empty and under 100 characters, and validates that new task due dates are not set in the past. To handle validation errors, I created custom unchecked exceptions: `InvalidTaskDataException` and `TaskNotFoundException`. Throwing these exceptions allows my business logic layers to halt operations safely and bubble errors up to the UI controller, where a try-catch loop prints a user-friendly error message without terminating the JVM run loop."

### Q6: Can you explain how you designed the update operation to feel premium in a command-line interface?
*   **Answer**: "In standard CLI programs, updating a record requires re-typing every single field. To improve the user experience, I designed an 'Enter-to-skip' default input mechanism. When updating, the app displays the current value of each field (e.g. `Title [Grocery Run]: `). If the user types a new value, the app validates and saves it. If the user presses `Enter` without typing, the app detects the empty input and retains the current value. This shows a high level of polished details in terminal interactions."

### Q7: How does your web demo work? How is it connected to the Java application?
*   **Answer**: "The web demo is a bonus standalone component designed to mirror the exact features of the Java application (adding, editing, deleting, sorting, and filtering tasks). It is built as a single, lightweight `index.html` file using pure vanilla JavaScript and CSS (no frameworks). It simulates local database persistence by using the browser's `localStorage` API under the key `tdms_v1`. This allows the user's browser to act as the local storage engine, making the project highly visual and instantly deployable on platforms like GitHub Pages."

### Q8: What features of Java 8+ did you use to write clean code?
*   **Answer**: "I made extensive use of **Java Streams** and **Lambda Expressions** in `TaskService.java`. When filtering by status or sorting by due date, instead of writing nested loops and modifying lists, I streamed the collection, applied filters, and gathered results. For sorting, I used `Comparator.comparing` and custom priority-weight comparators. I also used the modern `java.time` API (specifically `LocalDate` and `DateTimeFormatter`) instead of the legacy `java.util.Date` to avoid mutable date states and timezone complexities."

### Q9: If you had to scale this application for multiple concurrent users, what would you change?
*   **Answer**: "Since the repository currently writes the entire list of tasks back to a single flat CSV file, concurrent access would quickly lead to race conditions. If I were scaling this:
    1.  I would introduce a relational database like PostgreSQL or H2, wrapping transactions with JDBC or Spring Data JPA.
    2.  For file storage, I would implement **file locking** (`FileLock` in Java NIO) to prevent simultaneous writes.
    3.  I would transition the CLI application into a REST API using Spring Boot, exposing JSON endpoints and securing them with OAuth2."

### Q10: How did you structure your Git repository for this project?
*   **Answer**: "I followed a structured branching and commit strategy. I created a `.gitignore` file immediately to ensure class files, IntelliJ configs, and local data files were never tracked. I split development into incremental phases, making small, atomic commits with clear messages following standard prefix guidelines (e.g. `feat: ...`, `docs: ...`). I also planned my commits so that each step of development could be verified by a corresponding screenshot, showing a clear, professional development lifecycle."
