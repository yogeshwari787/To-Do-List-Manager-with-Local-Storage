# Testing Strategy & Scenarios

This document contains a comprehensive manual verification checklist and details structured automated unit testing suggestions to validate the reliability, resilience, and correct logic of the task manager.

---

## 1. Manual Verification Scenarios

| Test Case ID | Test Target | Steps to Execute | Expected Results | Status |
| :--- | :--- | :--- | :--- | :--- |
| **TC-01** | Valid Task Creation | Select option `1`. Enter Title "Learn Java Streams", Description "Complete map and filter exercises.", Priority "HIGH", Category "STUDY", Due Date "2026-10-31". | Task is successfully saved. Console prints confirmation containing generated ID (e.g. `T-1001`). CSV row is appended. | Pass |
| **TC-02** | Title Validation (Empty) | Select option `1`. Press Enter directly on Title. | App prints validation warning: `❌ Error: Task title cannot be empty or only whitespace.` and asks for input again. | Pass |
| **TC-03** | Title Validation (Length) | Select option `1`. Enter a title with more than 100 characters. | App prints: `❌ Error: Task title cannot exceed 100 characters.` and prompts for retry. | Pass |
| **TC-04** | Date Validation (Past Date) | Select option `1`. Enter Title "Do chores", Priority "LOW", Category "PERSONAL". Enter Due Date "2020-01-01". | App prints: `❌ Error: Due date cannot be in the past for new tasks.` and prompts for retry. | Pass |
| **TC-05** | ID Sequence Integrity | Add multiple tasks in succession. Check ID values. | IDs follow sequential increments: `T-1001`, `T-1002`, `T-1003` without overlapping. | Pass |
| **TC-06** | Task Update (Partial Skip) | Select option `3`. Enter `T-1001`. Press Enter (blank) for Title and Description. Change Priority to "CRITICAL". | Title and Description remain unchanged; Priority is updated to `CRITICAL` in database. | Pass |
| **TC-07** | Task Update (Invalid ID) | Select option `3`. Enter `T-9999` (non-existent). | Console logs: `❌ Error: Task with ID 'T-9999' was not found.` and returns safely to the main menu. | Pass |
| **TC-08** | Complete Task State | Select option `5`. Enter `T-1001`. | Task status transitions to `COMPLETED` and `completedDate` is set to today's date. | Pass |
| **TC-09** | Pending Task State | Select option `6`. Enter `T-1001`. | Task status transitions back to `PENDING` and `completedDate` is cleared back to `null` (shows N/A). | Pass |
| **TC-10** | Filter Tasks | Select option `8`, then `1` (Status), then `3` (Completed). | Only tasks with status `COMPLETED` are printed to the console. | Pass |
| **TC-11** | Sort Tasks | Select option `9`, then `2` (Priority). | Tasks list is printed ordered: `CRITICAL` first, then `HIGH`, `MEDIUM`, `LOW`. | Pass |
| **TC-12** | Overdue Task Alert | Edit a pending task's due date to yesterday. Select option `10`. | The task is listed in the overdue panel. Mark it completed, run option `10` again, task disappears. | Pass |
| **TC-13** | Auto-creation of Store | Delete `data/tasks.csv` manually. Start the app. | The folder `data/` and empty database file `tasks.csv` are created automatically with column headers on initialization. | Pass |
| **TC-14** | Resilient CSV Parser | Manually corrupt a row in `data/tasks.csv` (e.g. inject string into date field). Run the app and select view. | App starts up successfully. Console displays standard warning: `[WARNING] Skipping malformed row at line X...`. Other valid rows load. Warning is written to `logs/error.log`. | Pass |
| **TC-15** | Persistence Reload | Start application, add task `T-1004`, select `12` (Exit). Start application again, select option `2`. | Task `T-1004` is retrieved successfully showing persistence. | Pass |

---

## 2. Automated JUnit 5 Unit Testing Ideas

If you integrate this project with a build automation tool like Maven or Gradle, you can implement these JUnit 5 tests.

### Test 1: Task Parsing Resilience (`FileTaskRepositoryTest`)
*   **Goal**: Verify the CSV repository can parse correct rows and skip corrupt lines cleanly.
*   **Idea**:
    ```java
    @Test
    void testLoadTasksSkipsCorruptLines() {
        // Arrange
        String mockCsv = "id,title,description,priority,category,status,dueDate,createdDate,completedDate\n" +
                         "T-1001,Valid Task,Desc,HIGH,WORK,PENDING,2026-12-31,2026-07-14,\n" +
                         "CORRUPTED_ROW_DATA_WITHOUT_COMMAS\n" +
                         "T-1002,Another Task,Desc,LOW,PERSONAL,COMPLETED,2026-12-31,2026-07-14,2026-07-14";
        // Create custom repository reading from a StringReader mock and assert:
        // - Loaded task list size equals 2.
        // - Task 1 has ID "T-1001".
        // - Task 2 has ID "T-1002".
    }
    ```

### Test 2: Input Validator Title Bounds (`InputValidatorTest`)
*   **Goal**: Ensure exception constraints are enforced correctly for edge lengths.
*   **Idea**:
    ```java
    @Test
    void testTitleTooLongThrowsException() {
        String longTitle = "A".repeat(101);
        assertThrows(InvalidTaskDataException.class, () -> {
            InputValidator.validateTitle(longTitle);
        });
    }
    ```

### Test 3: ID Generation Continuity (`TaskServiceTest`)
*   **Goal**: Verify that ID generation remains sequential and avoids duplicates even if intermediary items are deleted.
*   **Idea**:
    ```java
    @Test
    void testNextIdIncrementsMaxEvenAfterDeletions() {
        TaskService service = new TaskService();
        service.addTask("Task 1", "Desc", TaskPriority.LOW, TaskCategory.WORK, LocalDate.now().plusDays(1)); // T-1001
        service.addTask("Task 2", "Desc", TaskPriority.LOW, TaskCategory.WORK, LocalDate.now().plusDays(1)); // T-1002
        service.deleteTask("T-1002");
        Task t3 = service.addTask("Task 3", "Desc", TaskPriority.LOW, TaskCategory.WORK, LocalDate.now().plusDays(1));
        assertEquals("T-1003", t3.getId()); // Verifies sequence remembers max bounds
    }
    ```

### Test 4: Completion State Dates (`TaskServiceTest`)
*   **Goal**: Verify that switching statuses sets or clears the completion date automatically.
*   **Idea**:
    ```java
    @Test
    void testMarkCompletedSetsCompletedDateToNow() {
        TaskService service = new TaskService();
        Task t = service.addTask("Sample", "Desc", TaskPriority.LOW, TaskCategory.PERSONAL, LocalDate.now().plusDays(1));
        assertNull(t.getCompletedDate());
        
        service.markCompleted(t.getId());
        assertEquals(LocalDate.now(), t.getCompletedDate());
        
        service.markPending(t.getId());
        assertNull(t.getCompletedDate());
    }
    ```

### Test 5: Overdue Filtering Logic (`TaskServiceTest`)
*   **Goal**: Verify that completed tasks are never flagged as overdue, even if their due date is in the past.
*   **Idea**:
    ```java
    @Test
    void testCompletedTasksAreNotOverdue() {
        TaskService service = new TaskService();
        // Add task with past due date
        Task t = service.addTask("Past Task", "Desc", TaskPriority.LOW, TaskCategory.OTHER, LocalDate.now().minusDays(5));
        
        // Assert it is flagged as overdue initially
        assertTrue(service.identifyOverdueTasks().stream().anyMatch(task -> task.getId().equals(t.getId())));
        
        // Mark completed
        service.markCompleted(t.getId());
        
        // Assert it is no longer flagged as overdue
        assertFalse(service.identifyOverdueTasks().stream().anyMatch(task -> task.getId().equals(t.getId())));
    }
    ```
