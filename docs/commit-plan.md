# 8-Day Proof-Building Commit Plan

This document outlines a structured, 8-day development commit workflow. By spacing out your commits, you build a credible git commit history that demonstrates incremental progression, architecture skills, and attention to detail.

---

## Commit Schedule

### Day 1: Project Setup & Infrastructure
*   **Goal**: Establish project directory layout and security configurations.
*   **Files to Commit**:
    *   `.gitignore`
    *   `screenshots/placeholder.md`
*   **Exact Commit Message**:
    ```text
    feat: initialize folder skeleton, .gitignore configurations, and screenshots setup
    ```
*   **Proof to Capture**: File explorer screenshot showing the clean structure of the project folders.

---

### Day 2: Domain Data Layer & Custom Exceptions
*   **Goal**: Define enums, core task models, and error bounds.
*   **Files to Commit**:
    *   `src/model/TaskPriority.java`
    *   `src/model/TaskStatus.java`
    *   `src/model/TaskCategory.java`
    *   `src/exception/TaskNotFoundException.java`
    *   `src/exception/InvalidTaskDataException.java`
*   **Exact Commit Message**:
    ```text
    feat: establish core enums and custom exceptions for task domain model
    ```
*   **Proof to Capture**: Code snippets of `TaskPriority.java` and `TaskNotFoundException.java` open in your IDE.

---

### Day 3: Task Model & CSV Parsing Algorithms
*   **Goal**: Implement the `Task` class and custom serialization to CSV strings.
*   **Files to Commit**:
    *   `src/model/Task.java`
*   **Exact Commit Message**:
    ```text
    feat: implement Task model class with custom CSV row serialization and parsing mechanics
    ```
*   **Proof to Capture**: Unit checks or console logs showing a mock Task instance serializing into a CSV row string.

---

### Day 4: Repository Layer & File persistence
*   **Goal**: Connect database files to service modules.
*   **Files to Commit**:
    *   `src/repository/FileTaskRepository.java`
*   **Exact Commit Message**:
    ```text
    feat: implement FileTaskRepository for CSV file read/write operations and error logging
    ```
*   **Proof to Capture**: A screenshot of `data/tasks.csv` containing headers, or the `logs/error.log` auto-creation check.

---

### Day 5: Service Layer Operations & Input Validation
*   **Goal**: Set up task creation, searching, sorting, filters, and input bounds.
*   **Files to Commit**:
    *   `src/utility/InputValidator.java`
    *   `src/service/TaskService.java`
*   **Exact Commit Message**:
    ```text
    feat: implement InputValidator checks and TaskService business layer CRUD operations
    ```
*   **Proof to Capture**: Screenshot of `TaskService.java` showing sorting/filtering logic implemented with streams.

---

### Day 6: Main CLI Interface
*   **Goal**: Build the user interface interactive driver loops.
*   **Files to Commit**:
    *   `src/main/Main.java`
*   **Exact Commit Message**:
    ```text
    feat: implement menu-driven CLI in Main.java with input validation error recovery
    ```
*   **Proof to Capture**: Terminal screenshot showing the main menu rendered cleanly.

---

### Day 7: Documentation & Verification
*   **Goal**: Deliver guides and simulation test matrices.
*   **Files to Commit**:
    *   `README.md`
    *   `docs/simulation.md`
    *   `docs/testing.md`
    *   `docs/github-strategy.md`
*   **Exact Commit Message**:
    ```text
    docs: add project README, architecture diagrams, manual test logs, and CLI simulation scripts
    ```
*   **Proof to Capture**: Visual screenshot of the `README.md` file rendered nicely inside GitHub or an IDE markdown viewer.

---

### Day 8: Web Demo Integration
*   **Goal**: Complete the matching interactive web UI.
*   **Files to Commit**:
    *   `web-demo/index.html`
    *   `web-demo/README.md`
*   **Exact Commit Message**:
    ```text
    feat: add interactive single-page web app demo with localStorage persistence
    ```
*   **Proof to Capture**: Screenshot of the browser open on the web demo showing task cards and the dashboard statistics.
