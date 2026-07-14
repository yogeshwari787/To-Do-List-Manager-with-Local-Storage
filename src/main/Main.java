package main;

import exception.InvalidTaskDataException;
import exception.TaskNotFoundException;
import model.*;
import service.TaskService;
import utility.InputValidator;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

/**
 * Driver CLI application for the To-Do List Manager.
 * Manages CLI loops, processes selections, and prompts users safely.
 */
public class Main {
    private static final TaskService service = new TaskService();
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("====================================================");
        System.out.println(" Welcome to the To-Do List Manager with Local Storage");
        System.out.println("====================================================");

        while (running) {
            printMainMenu();
            int choice = selectMenuOption(scanner, 1, 12);

            try {
                switch (choice) {
                    case 1:
                        handleAddTask(scanner);
                        break;
                    case 2:
                        handleViewAllTasks();
                        break;
                    case 3:
                        handleUpdateTask(scanner);
                        break;
                    case 4:
                        handleDeleteTask(scanner);
                        break;
                    case 5:
                        handleMarkCompleted(scanner);
                        break;
                    case 6:
                        handleMarkPending(scanner);
                        break;
                    case 7:
                        handleSearchTask(scanner);
                        break;
                    case 8:
                        handleFilterTasks(scanner);
                        break;
                    case 9:
                        handleSortTasks(scanner);
                        break;
                    case 10:
                        handleViewOverdueTasks();
                        break;
                    case 11:
                        handleTaskSummary();
                        break;
                    case 12:
                        System.out.println("\n✔ Data saved successfully to local CSV store. Goodbye!");
                        running = false;
                        break;
                }
            } catch (Exception e) {
                System.out.println("\n❌ Error: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("\n===== TO-DO LIST MANAGER =====");
        System.out.println("1. Add Task");
        System.out.println("2. View All Tasks");
        System.out.println("3. Update Task");
        System.out.println("4. Delete Task");
        System.out.println("5. Mark Task Completed");
        System.out.println("6. Mark Task Pending");
        System.out.println("7. Search Task by Title");
        System.out.println("8. Filter Tasks (Status / Priority / Category)");
        System.out.println("9. Sort Tasks (Due Date / Priority)");
        System.out.println("10. View Overdue Tasks");
        System.out.println("11. Task Summary");
        System.out.println("12. Exit");
        System.out.println("==============================");
    }

    private static void handleAddTask(Scanner scanner) {
        System.out.println("\n--- Add New Task ---");
        System.out.print("Enter Title: ");
        String title = scanner.nextLine().trim();
        
        System.out.print("Enter Description: ");
        String description = scanner.nextLine().trim();

        TaskPriority priority = selectEnum(scanner, "Priority", TaskPriority.values());
        TaskCategory category = selectEnum(scanner, "Category", TaskCategory.values());
        LocalDate dueDate = selectDate(scanner, "Due Date", true);

        Task newTask = service.addTask(title, description, priority, category, dueDate);
        System.out.println("\n✔ Task added successfully. ID: " + newTask.getId());
    }

    private static void handleViewAllTasks() {
        System.out.println("\n--- All Tasks ---");
        List<Task> tasks = service.viewAllTasks();
        if (tasks.isEmpty()) {
            System.out.println("No tasks found in database.");
        } else {
            tasks.forEach(System.out::println);
        }
    }

    private static void handleUpdateTask(Scanner scanner) {
        System.out.println("\n--- Update Task ---");
        System.out.print("Enter Task ID to update (e.g. T-1001): ");
        String id = scanner.nextLine().trim();

        // Check if task exists first to print descriptive output
        List<Task> all = service.viewAllTasks();
        Task existingTask = all.stream()
                .filter(t -> t.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElseThrow(() -> new TaskNotFoundException("Task with ID '" + id + "' was not found."));

        System.out.println("\nCurrent Task Details:");
        System.out.println(existingTask);

        System.out.println("\n--- Enter new details (Leave blank and press Enter to keep current values) ---");

        System.out.print("Enter Title [" + existingTask.getTitle() + "]: ");
        String titleInput = scanner.nextLine().trim();
        String title = titleInput.isEmpty() ? existingTask.getTitle() : titleInput;

        System.out.print("Enter Description [" + existingTask.getDescription() + "]: ");
        String descInput = scanner.nextLine().trim();
        String description = descInput.isEmpty() ? existingTask.getDescription() : descInput;

        TaskPriority priority = selectEnumOptional(scanner, "Priority", TaskPriority.values(), existingTask.getPriority());
        TaskCategory category = selectEnumOptional(scanner, "Category", TaskCategory.values(), existingTask.getCategory());
        TaskStatus status = selectEnumOptional(scanner, "Status", TaskStatus.values(), existingTask.getStatus());
        LocalDate dueDate = selectDateOptional(scanner, "Due Date", existingTask.getDueDate());

        Task updated = service.updateTask(id, title, description, priority, category, status, dueDate);
        System.out.println("\n✔ Task updated successfully. ID: " + updated.getId());
    }

    private static void handleDeleteTask(Scanner scanner) {
        System.out.println("\n--- Delete Task ---");
        System.out.print("Enter Task ID to delete: ");
        String id = scanner.nextLine().trim();
        service.deleteTask(id);
        System.out.println("\n✔ Task deleted successfully. ID: " + id);
    }

    private static void handleMarkCompleted(Scanner scanner) {
        System.out.println("\n--- Mark Task Completed ---");
        System.out.print("Enter Task ID: ");
        String id = scanner.nextLine().trim();
        Task task = service.markCompleted(id);
        System.out.println("\n✔ Task marked COMPLETED successfully. ID: " + task.getId());
    }

    private static void handleMarkPending(Scanner scanner) {
        System.out.println("\n--- Mark Task Pending ---");
        System.out.print("Enter Task ID: ");
        String id = scanner.nextLine().trim();
        Task task = service.markPending(id);
        System.out.println("\n✔ Task marked PENDING successfully. ID: " + task.getId());
    }

    private static void handleSearchTask(Scanner scanner) {
        System.out.println("\n--- Search Tasks ---");
        System.out.print("Enter title keyword to search: ");
        String query = scanner.nextLine().trim();
        List<Task> results = service.searchByTitle(query);
        if (results.isEmpty()) {
            System.out.println("No matching tasks found.");
        } else {
            results.forEach(System.out::println);
        }
    }

    private static void handleFilterTasks(Scanner scanner) {
        System.out.println("\n--- Filter Tasks ---");
        System.out.println("Filter by:");
        System.out.println("1. Status");
        System.out.println("2. Priority");
        System.out.println("3. Category");
        int option = selectMenuOption(scanner, 1, 3);

        List<Task> results;
        if (option == 1) {
            TaskStatus status = selectEnum(scanner, "Status", TaskStatus.values());
            results = service.filterByStatus(status);
        } else if (option == 2) {
            TaskPriority priority = selectEnum(scanner, "Priority", TaskPriority.values());
            results = service.filterByPriority(priority);
        } else {
            TaskCategory category = selectEnum(scanner, "Category", TaskCategory.values());
            results = service.filterByCategory(category);
        }

        if (results.isEmpty()) {
            System.out.println("No tasks found matching criteria.");
        } else {
            results.forEach(System.out::println);
        }
    }

    private static void handleSortTasks(Scanner scanner) {
        System.out.println("\n--- Sort Tasks ---");
        System.out.println("Sort by:");
        System.out.println("1. Due Date (Ascending - Nearest due first)");
        System.out.println("2. Priority (Descending - Critical first)");
        int option = selectMenuOption(scanner, 1, 2);

        List<Task> results = (option == 1) ? service.sortByDueDate() : service.sortByPriority();
        if (results.isEmpty()) {
            System.out.println("No tasks available to sort.");
        } else {
            results.forEach(System.out::println);
        }
    }

    private static void handleViewOverdueTasks() {
        System.out.println("\n--- Overdue Tasks Alert ---");
        List<Task> overdue = service.identifyOverdueTasks();
        if (overdue.isEmpty()) {
            System.out.println("Great news! You have no overdue tasks.");
        } else {
            overdue.forEach(System.out::println);
        }
    }

    private static void handleTaskSummary() {
        System.out.println("\n" + service.generateTaskSummary());
    }

    // Helper Input Read Methods
    private static int selectMenuOption(Scanner scanner, int min, int max) {
        while (true) {
            System.out.print("Enter selection (" + min + "-" + max + "): ");
            String input = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(input);
                InputValidator.validateMenuChoice(choice, min, max);
                return choice;
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a valid number.");
            } catch (InvalidTaskDataException e) {
                System.out.println("❌ " + e.getMessage());
            }
        }
    }

    private static <T extends Enum<T>> T selectEnum(Scanner scanner, String label, T[] values) {
        while (true) {
            System.out.println("Select " + label + ":");
            for (int i = 0; i < values.length; i++) {
                System.out.println("  " + (i + 1) + ". " + values[i].name());
            }
            System.out.print("Enter choice (1-" + values.length + "): ");
            String input = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(input);
                return InputValidator.validateEnumChoice(choice, values);
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a numeric choice.");
            } catch (InvalidTaskDataException e) {
                System.out.println("❌ " + e.getMessage());
            }
        }
    }

    private static <T extends Enum<T>> T selectEnumOptional(Scanner scanner, String label, T[] values, T currentValue) {
        while (true) {
            System.out.println("Select new " + label + " (or press Enter to keep current '" + currentValue.name() + "'):");
            for (int i = 0; i < values.length; i++) {
                System.out.println("  " + (i + 1) + ". " + values[i].name());
            }
            System.out.print("Enter choice (1-" + values.length + "): ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                return currentValue;
            }
            try {
                int choice = Integer.parseInt(input);
                return InputValidator.validateEnumChoice(choice, values);
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a numeric choice.");
            } catch (InvalidTaskDataException e) {
                System.out.println("❌ " + e.getMessage());
            }
        }
    }

    private static LocalDate selectDate(Scanner scanner, String label, boolean isNewTask) {
        while (true) {
            System.out.print("Enter " + label + " (YYYY-MM-DD): ");
            String input = scanner.nextLine().trim();
            try {
                LocalDate date = LocalDate.parse(input, DATE_FORMATTER);
                InputValidator.validateDate(date, isNewTask);
                return date;
            } catch (java.time.format.DateTimeParseException e) {
                System.out.println("❌ Invalid format. Use YYYY-MM-DD (e.g. " + LocalDate.now() + ").");
            } catch (InvalidTaskDataException e) {
                System.out.println("❌ " + e.getMessage());
            }
        }
    }

    private static LocalDate selectDateOptional(Scanner scanner, String label, LocalDate currentValue) {
        while (true) {
            System.out.print("Enter new " + label + " [" + currentValue + "] (or press Enter to keep): ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                return currentValue;
            }
            try {
                LocalDate date = LocalDate.parse(input, DATE_FORMATTER);
                InputValidator.validateDate(date, false);
                return date;
            } catch (java.time.format.DateTimeParseException e) {
                System.out.println("❌ Invalid format. Use YYYY-MM-DD (e.g. " + LocalDate.now() + ").");
            } catch (InvalidTaskDataException e) {
                System.out.println("❌ " + e.getMessage());
            }
        }
    }
}
