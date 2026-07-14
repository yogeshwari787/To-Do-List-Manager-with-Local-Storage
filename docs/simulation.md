# Virtual Simulation Script

This script shows a complete CLI walkthrough session of the **To-Do List Manager with Local Storage**, showing exact inputs (prefixed by `>`) and formatted terminal outputs. Use this script to demonstrate how the program behaves without compiling it immediately.

---

### Phase 1: Application Start-up
```text
====================================================
 Welcome to the To-Do List Manager with Local Storage
====================================================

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

### Action 1: Add a Study Task
```text
Enter selection (1-12): > 1

--- Add New Task ---
Enter Title: > Java Generics Study
Enter Description: > Study wildcards and bounded type parameters.
Select Priority:
  1. LOW
  2. MEDIUM
  3. HIGH
  4. CRITICAL
Enter choice (1-4): > 3
Select Category:
  1. PERSONAL
  2. STUDY
  3. WORK
  4. HEALTH
  5. SHOPPING
  6. OTHER
Enter choice (1-6): > 2
Enter Due Date (YYYY-MM-DD): > 2026-08-01

✔ Task added successfully. ID: T-1001
```

### Action 2: Add a Work Task
```text
Enter selection (1-12): > 1

--- Add New Task ---
Enter Title: > Production Bug Fix
Enter Description: > Fix NPE in transaction service database connection.
Select Priority:
  1. LOW
  2. MEDIUM
  3. HIGH
  4. CRITICAL
Enter choice (1-4): > 4
Select Category:
  1. PERSONAL
  2. STUDY
  3. WORK
  4. HEALTH
  5. SHOPPING
  6. OTHER
Enter choice (1-6): > 3
Enter Due Date (YYYY-MM-DD): > 2026-07-15

✔ Task added successfully. ID: T-1002
```

### Action 3: Add a Shopping Task (Due in past to trigger overdue simulation later)
```text
Enter selection (1-12): > 1

--- Add New Task ---
Enter Title: > Grocery Run
Enter Description: > Buy fruits, cereal, and coffee.
Select Priority:
  1. LOW
  2. MEDIUM
  3. HIGH
  4. CRITICAL
Enter choice (1-4): > 1
Select Category:
  1. PERSONAL
  2. STUDY
  3. WORK
  4. HEALTH
  5. SHOPPING
  6. OTHER
Enter choice (1-6): > 5

// Attempting to enter past date to trigger validator
Enter Due Date (YYYY-MM-DD): > 2026-07-01
❌ Error: Due date cannot be in the past for new tasks. Today is 2026-07-14.
Enter Due Date (YYYY-MM-DD): > 2026-07-20

✔ Task added successfully. ID: T-1003
```

### Action 4: View All Tasks
```text
Enter selection (1-12): > 2

--- All Tasks ---
┌────────────────────────────────────────────────────────┐
│ ID: T-1001                                             │
│ Title: Java Generics Study                             │
│ Status: PENDING                                        │
│ Category: STUDY                                        │
│ Priority: HIGH                                         │
│ Due Date: 2026-08-01                                   │
│ Created: 2026-07-14                                    │
│ Completed: N/A                                         │
├────────────────────────────────────────────────────────┤
│ Description: Study wildcards and bounded type parame...│
└────────────────────────────────────────────────────────┘
┌────────────────────────────────────────────────────────┐
│ ID: T-1002                                             │
│ Title: Production Bug Fix                              │
│ Status: PENDING                                        │
│ Category: WORK                                         │
│ Priority: CRITICAL                                     │
│ Due Date: 2026-07-15                                   │
│ Created: 2026-07-14                                    │
│ Completed: N/A                                         │
├────────────────────────────────────────────────────────┤
│ Description: Fix NPE in transaction service database...│
└────────────────────────────────────────────────────────┘
┌────────────────────────────────────────────────────────┐
│ ID: T-1003                                             │
│ Title: Grocery Run                                     │
│ Status: PENDING                                        │
│ Category: SHOPPING                                     │
│ Priority: LOW                                          │
│ Due Date: 2026-07-20                                   │
│ Created: 2026-07-14                                    │
│ Completed: N/A                                         │
├────────────────────────────────────────────────────────┤
│ Description: Buy fruits, cereal, and coffee.           │
└────────────────────────────────────────────────────────┘
```

### Action 5: Update a Task's Due Date (and title/desc) using Skip Option
```text
Enter selection (1-12): > 3

--- Update Task ---
Enter Task ID to update (e.g. T-1001): > T-1003

Current Task Details:
┌────────────────────────────────────────────────────────┐
│ ID: T-1003                                             │
│ Title: Grocery Run                                     │
│ Status: PENDING                                        │
│ Category: SHOPPING                                     │
│ Priority: LOW                                          │
│ Due Date: 2026-07-20                                   │
│ Created: 2026-07-14                                    │
│ Completed: N/A                                         │
├────────────────────────────────────────────────────────┤
│ Description: Buy fruits, cereal, and coffee.           │
└────────────────────────────────────────────────────────┘

--- Enter new details (Leave blank and press Enter to keep current values) ---
Enter Title [Grocery Run]: > Grocery Run (Organic)
Enter Description [Buy fruits, cereal, and coffee.]: > 
Select new Priority (or press Enter to keep current 'LOW'):
  1. LOW
  2. MEDIUM
  3. HIGH
  4. CRITICAL
Enter choice (1-4): > 
Select new Category (or press Enter to keep current 'SHOPPING'):
  1. PERSONAL
  2. STUDY
  3. WORK
  4. HEALTH
  5. SHOPPING
  6. OTHER
Enter choice (1-6): > 
Select new Status (or press Enter to keep current 'PENDING'):
  1. PENDING
  2. IN_PROGRESS
  3. COMPLETED
Enter choice (1-3): > 
Enter new Due Date [2026-07-20] (or press Enter to keep): > 2026-07-13

✔ Task updated successfully. ID: T-1003
```
*Note: Due Date is now set to 2026-07-13, which is before today's date (2026-07-14), making it overdue.*

### Action 6: Mark a Task Completed
```text
Enter selection (1-12): > 5

--- Mark Task Completed ---
Enter Task ID: > T-1002

✔ Task marked COMPLETED successfully. ID: T-1002
```

### Action 7: Filter Pending Tasks
```text
Enter selection (1-12): > 8

--- Filter Tasks ---
Filter by:
1. Status
2. Priority
3. Category
Enter selection (1-3): > 1
Select Status:
  1. PENDING
  2. IN_PROGRESS
  3. COMPLETED
Enter choice (1-3): > 1

┌────────────────────────────────────────────────────────┐
│ ID: T-1001                                             │
│ Title: Java Generics Study                             │
│ Status: PENDING                                        │
│ Category: STUDY                                        │
│ Priority: HIGH                                         │
│ Due Date: 2026-08-01                                   │
│ Created: 2026-07-14                                    │
│ Completed: N/A                                         │
├────────────────────────────────────────────────────────┤
│ Description: Study wildcards and bounded type parame...│
└────────────────────────────────────────────────────────┘
┌────────────────────────────────────────────────────────┐
│ ID: T-1003                                             │
│ Title: Grocery Run (Organic)                           │
│ Status: PENDING                                        │
│ Category: SHOPPING                                     │
│ Priority: LOW                                          │
│ Due Date: 2026-07-13                                   │
│ Created: 2026-07-14                                    │
│ Completed: N/A                                         │
├────────────────────────────────────────────────────────┤
│ Description: Buy fruits, cereal, and coffee.           │
└────────────────────────────────────────────────────────┘
```

### Action 8: Sort Tasks by Priority (Descending)
```text
Enter selection (1-12): > 9

--- Sort Tasks ---
Sort by:
1. Due Date (Ascending - Nearest due first)
2. Priority (Descending - Critical first)
Enter selection (1-2): > 2

┌────────────────────────────────────────────────────────┐
│ ID: T-1002                                             │
│ Title: Production Bug Fix                              │
│ Status: COMPLETED                                      │
│ Category: WORK                                         │
│ Priority: CRITICAL                                     │
│ Due Date: 2026-07-15                                   │
│ Created: 2026-07-14                                    │
│ Completed: 2026-07-14                                  │
├────────────────────────────────────────────────────────┤
│ Description: Fix NPE in transaction service database...│
└────────────────────────────────────────────────────────┘
┌────────────────────────────────────────────────────────┐
│ ID: T-1001                                             │
│ Title: Java Generics Study                             │
│ Status: PENDING                                        │
│ Category: STUDY                                        │
│ Priority: HIGH                                         │
│ Due Date: 2026-08-01                                   │
│ Created: 2026-07-14                                    │
│ Completed: N/A                                         │
├────────────────────────────────────────────────────────┤
│ Description: Study wildcards and bounded type parame...│
└────────────────────────────────────────────────────────┘
┌────────────────────────────────────────────────────────┐
│ ID: T-1003                                             │
│ Title: Grocery Run (Organic)                           │
│ Status: PENDING                                        │
│ Category: SHOPPING                                     │
│ Priority: LOW                                          │
│ Due Date: 2026-07-13                                   │
│ Created: 2026-07-14                                    │
│ Completed: N/A                                         │
├────────────────────────────────────────────────────────┤
│ Description: Buy fruits, cereal, and coffee.           │
└────────────────────────────────────────────────────────┘
```

### Action 9: View Overdue Tasks
```text
Enter selection (1-12): > 10

--- Overdue Tasks Alert ---
┌────────────────────────────────────────────────────────┐
│ ID: T-1003                                             │
│ Title: Grocery Run (Organic)                           │
│ Status: PENDING                                        │
│ Category: SHOPPING                                     │
│ Priority: LOW                                          │
│ Due Date: 2026-07-13                                   │
│ Created: 2026-07-14                                    │
│ Completed: N/A                                         │
├────────────────────────────────────────────────────────┤
│ Description: Buy fruits, cereal, and coffee.           │
└────────────────────────────────────────────────────────┘
```

### Action 10: Delete a Task
```text
Enter selection (1-12): > 4

--- Delete Task ---
Enter Task ID to delete: > T-1003

✔ Task deleted successfully. ID: T-1003
```

### Action 11: Task Summary Report
```text
Enter selection (1-12): > 11

=========================================
             TASK SUMMARY REPORT         
=========================================
Total Tasks Managed: 2
Overdue Tasks Alert: 0
-----------------------------------------
Breakdown by Status:
  PENDING     : 1
  IN_PROGRESS : 0
  COMPLETED   : 1
-----------------------------------------
Breakdown by Priority:
  LOW         : 0
  MEDIUM      : 0
  HIGH        : 1
  CRITICAL    : 1
=========================================
```

### Action 12: Exit
```text
Enter selection (1-12): > 12

✔ Data saved successfully to local CSV store. Goodbye!
```

---

### Phase 2: Application Restart & Data Verification
*(Simulates reloading the app in a new JVM execution session to prove CSV file handling is reloading the exact state automatically)*

```text
====================================================
 Welcome to the To-Do List Manager with Local Storage
====================================================

===== TO-DO LIST MANAGER =====
1. Add Task
...
==============================
Enter selection (1-12): > 2

--- All Tasks ---
┌────────────────────────────────────────────────────────┐
│ ID: T-1001                                             │
│ Title: Java Generics Study                             │
│ Status: PENDING                                        │
│ Category: STUDY                                        │
│ Priority: HIGH                                         │
│ Due Date: 2026-08-01                                   │
│ Created: 2026-07-14                                    │
│ Completed: N/A                                         │
├────────────────────────────────────────────────────────┤
│ Description: Study wildcards and bounded type parame...│
└────────────────────────────────────────────────────────┘
┌────────────────────────────────────────────────────────┐
│ ID: T-1002                                             │
│ Title: Production Bug Fix                              │
│ Status: COMPLETED                                      │
│ Category: WORK                                         │
│ Priority: CRITICAL                                     │
│ Due Date: 2026-07-15                                   │
│ Created: 2026-07-14                                    │
│ Completed: 2026-07-14                                  │
├────────────────────────────────────────────────────────┤
│ Description: Fix NPE in transaction service database...│
└────────────────────────────────────────────────────────┘
```
*Verification: Data reloads perfectly, maintaining IDs, dates, and complete status states.*
