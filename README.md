# To-Do List Manager with Local Storage
A complete, production-grade, vanilla Java CLI Task Management Application featuring custom CSV persistence, data validation, and advanced sorting/filtering mechanisms.

---

### Folder Directory Overview
*   `src/` — Contains application source files divided into packages matching clean architecture guidelines (`model`, `service`, `repository`, `utility`, `exception`, `main`).
*   `data/` — Holds the `tasks.csv` file which serves as our local database (auto-generated on launch).
*   `outputs/` — Logs output mock CLI sessions to inspect terminal formatting and structure.
*   `logs/` — Contains runtime logging logs (`error.log`) detailing corrupt rows skipped during initialization.
*   `screenshots/` — Directory reserved for uploading visual run guides for GitHub or LinkedIn.
*   `docs/` — Includes structural project documentation, manual testing logs, commit plans, and interview guides.
*   `web-demo/` — Bonus folder containing a fully responsive, modern dark-mode vanilla web app.

---

## 1. Project Overview & Problem Statement
Task tracking is essential for developer productivity and software engineering teams. This project implements a lightweight, terminal-based task management solution written in Java. It allows users to create, search, update, delete, sort, and group tasks with local persistence.

Unlike standard basic CLI programs, this application focuses heavily on reliability, proper validation, clean formatting, and resilience to corrupt databases.

## 2. Architecture & Design

### Data Flow Architecture
Below is the text-based architecture diagram detailing interactions between classes:

```mermaid
graph TD
    Main[Main CLI Driver] -->|Validates Input| Validator[InputValidator]
    Main -->|Calls Operations| Service[TaskService]
    Service -->|Uses Models| Task[Task Model]
    Service -->|Performs CRUD| Repo[FileTaskRepository]
    Repo -->|Reads/Writes CSV| CSV[(data/tasks.csv)]
    Repo -->|Logs Errors| Logs[logs/error.log]
```

### Task Lifecycle State Machine
```mermaid
stateDiagram-v2
    [*] --> PENDING : Create Task
    PENDING --> IN_PROGRESS : Update Status
    IN_PROGRESS --> COMPLETED : Mark Completed (Sets Completed Date)
    COMPLETED --> PENDING : Mark Pending (Clears Completed Date)
    PENDING --> [*] : Delete Task
    IN_PROGRESS --> [*] : Delete Task
    COMPLETED --> [*] : Delete Task
```

## 3. Java Concepts Used
1.  **Encapsulation**: Models like `Task` protect internal states, exposing fields through setters and getters.
2.  **Robust Exception Handling**: Custom unchecked exceptions (`TaskNotFoundException` and `InvalidTaskDataException`) enforce boundary conditions without crashing.
3.  **Generics**: Used in validation methods for enums (`InputValidator.validateEnumChoice`).
4.  **Java Stream API**: Utilized for sorting, filtering, and generating status/priority counts in reports.
5.  **Polymorphism & File IO**: Streams, `BufferedReader`, and `BufferedWriter` ensure clean resource handling.

## 4. Local Storage Approach (Why CSV?)
For local data storage, this application implements a custom CSV parser and formatter via vanilla Java File handling (no external CSV libraries).
*   **Why CSV vs. JSON/Serialization?**: Object serialization in Java creates binary outputs that are unreadable by text editors and highly coupled to class signatures, leading to parsing failures if code changes. JSON parsing in core Java is verbose and typically requires external libraries like Jackson or Gson. CSV (Comma-Separated Values) format remains universally readable, easily inspected in spreadsheet editors like Excel, simple to parse line-by-line, and functions as an excellent proof-of-work showing custom serialization algorithms.

## 5. Folder Structure
```
To-Do-List-Manager-Local-Storage/
├── src/
│   ├── model/          (Task.java, TaskPriority.java, TaskStatus.java, TaskCategory.java)
│   ├── service/         (TaskService.java)
│   ├── repository/      (FileTaskRepository.java)
│   ├── utility/         (InputValidator.java)
│   ├── exception/        (TaskNotFoundException.java, InvalidTaskDataException.java)
│   └── main/            (Main.java)
├── data/                (tasks.csv — auto-created on first run)
├── outputs/             (sample console output logs)
├── logs/                (error logs - error.log)
├── screenshots/          (empty folder with placeholder note)
├── docs/                (simulation.md, testing.md, github-strategy.md, commit-plan.md, etc.)
├── README.md
├── .gitignore
└── web-demo/            (bonus single-file interactive web demo)
```

## 6. How to Run

### Command Line (Standard JDK 17+)
1.  Navigate to the project root directory.
2.  Compile the source files:
    ```bash
    javac -d out src/**/*.java
    ```
3.  Run the application:
    ```bash
    java -cp out main.Main
    ```

### Running in IntelliJ IDEA
1.  Open IntelliJ and select **Open**.
2.  Choose the project root directory folder.
3.  Right-click `src/main/Main.java` and select **Run 'Main.main()'**.

### Running in Eclipse
1.  Import as an **Existing Project** or create a new Java Project pointing to this source folder.
2.  Right-click `src/main/Main.java` -> **Run As** -> **Java Application**.

---

## 7. Sample Console Outputs

### Main Menu
```
===== TO-DO LIST MANAGER =====
1. Add Task
2. View All Tasks
3. Update Task
4. Delete Task
5. Mark Task Completed
6. Mark Task Pending
7. Search Task by Title
8. Filter Tasks (Status / Priority / Category)
9. Sort Tasks (Due Date / Priority)
10. View Overdue Tasks
11. Task Summary
12. Exit
==============================
Enter selection (1-12): 
```

### Visual Representation of a Task Card
```
┌────────────────────────────────────────────────────────┐
│ ID: T-1001                                             │
│ Title: Refactor CSV Repository Engine                  │
│ Status: PENDING                                        │
│ Category: WORK                                         │
│ Priority: CRITICAL                                     │
│ Due Date: 2026-07-13                                   │
│ Created: 2026-07-14                                    │
│ Completed: N/A                                         │
├────────────────────────────────────────────────────────┤
│ Description: Improve code quality by adding unit te... │
└────────────────────────────────────────────────────────┘
```

---

## 8. Limitations & Future Scope
*   **Single User Execution**: Designed for single terminal instances; concurrent database edits might overwrite entries. (Future scope: Implement file locking).
*   **Search limitations**: The text search is currently case-insensitive substring matching. (Future scope: Regex / fuzzy search algorithms).

## 9. Learning Outcomes
*   Architected clean multi-tiered repository-service structures in Java.
*   Enforced domain constraints using robust validation frameworks.
*   Mastered custom text-based serializations and defensive error log files.

---

## 10. Author
*   **[Your Name]** - Software Developer / Backend Architect
*   LinkedIn: `[Your LinkedIn Link]`
*   GitHub: `[Your GitHub Profile]`
