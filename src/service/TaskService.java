package service;

import exception.InvalidTaskDataException;
import exception.TaskNotFoundException;
import model.*;
import repository.FileTaskRepository;
import utility.InputValidator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * Service class that coordinates task operations, validations, sorting, filtering, and persistence.
 */
public class TaskService {
    private final FileTaskRepository repository;
    private final List<Task> tasks;

    /**
     * Constructs a TaskService, loading existing tasks from the repository.
     */
    public TaskService() {
        this.repository = new FileTaskRepository();
        this.tasks = repository.loadTasks();
    }

    /**
     * Constructs a TaskService with a custom repository (for testing).
     */
    public TaskService(FileTaskRepository repository) {
        this.repository = repository;
        this.tasks = repository.loadTasks();
    }

    /**
     * Creates and adds a new Task to the list, then persists changes.
     *
     * @return The newly created Task object.
     */
    public Task addTask(String title, String description, TaskPriority priority, 
                        TaskCategory category, LocalDate dueDate) {
        // Validate inputs using InputValidator
        InputValidator.validateTitle(title);
        InputValidator.validateDate(dueDate, true);

        String id = generateNextId();
        LocalDate createdDate = LocalDate.now();
        
        Task newTask = new Task(id, title, description, priority, category, 
                                TaskStatus.PENDING, dueDate, createdDate, null);
        
        tasks.add(newTask);
        repository.saveTasks(tasks);
        return newTask;
    }

    /**
     * Retrieves all tasks currently managed.
     *
     * @return List of tasks.
     */
    public List<Task> viewAllTasks() {
        return new ArrayList<>(tasks);
    }

    /**
     * Updates an existing task with new values and persists changes.
     *
     * @throws TaskNotFoundException if the task ID does not exist.
     */
    public Task updateTask(String id, String title, String description, TaskPriority priority,
                           TaskCategory category, TaskStatus status, LocalDate dueDate) {
        Task task = findById(id);

        InputValidator.validateTitle(title);
        InputValidator.validateDate(dueDate, false);

        task.setTitle(title);
        task.setDescription(description);
        task.setPriority(priority);
        task.setCategory(category);
        
        // Handle transitions for completion dates
        if (status == TaskStatus.COMPLETED && task.getStatus() != TaskStatus.COMPLETED) {
            task.setCompletedDate(LocalDate.now());
        } else if (status != TaskStatus.COMPLETED) {
            task.setCompletedDate(null);
        }
        task.setStatus(status);
        task.setDueDate(dueDate);

        repository.saveTasks(tasks);
        return task;
    }

    /**
     * Deletes a task from the list and persists changes.
     *
     * @throws TaskNotFoundException if the task ID does not exist.
     */
    public void deleteTask(String id) {
        Task task = findById(id);
        tasks.remove(task);
        repository.saveTasks(tasks);
    }

    /**
     * Marks a task status as COMPLETED and sets the completion date to today.
     *
     * @throws TaskNotFoundException if the task ID does not exist.
     */
    public Task markCompleted(String id) {
        Task task = findById(id);
        task.setStatus(TaskStatus.COMPLETED);
        task.setCompletedDate(LocalDate.now());
        repository.saveTasks(tasks);
        return task;
    }

    /**
     * Marks a task status as PENDING and resets the completion date.
     *
     * @throws TaskNotFoundException if the task ID does not exist.
     */
    public Task markPending(String id) {
        Task task = findById(id);
        task.setStatus(TaskStatus.PENDING);
        task.setCompletedDate(null);
        repository.saveTasks(tasks);
        return task;
    }

    /**
     * Searches for tasks whose titles contain the specified keyword (case-insensitive).
     */
    public List<Task> searchByTitle(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return viewAllTasks();
        }
        String lowerKeyword = keyword.toLowerCase();
        return tasks.stream()
                .filter(t -> t.getTitle().toLowerCase().contains(lowerKeyword))
                .collect(Collectors.toList());
    }

    /**
     * Filters tasks matching a specific status.
     */
    public List<Task> filterByStatus(TaskStatus status) {
        return tasks.stream()
                .filter(t -> t.getStatus() == status)
                .collect(Collectors.toList());
    }

    /**
     * Filters tasks matching a specific priority level.
     */
    public List<Task> filterByPriority(TaskPriority priority) {
        return tasks.stream()
                .filter(t -> t.getPriority() == priority)
                .collect(Collectors.toList());
    }

    /**
     * Filters tasks matching a specific category.
     */
    public List<Task> filterByCategory(TaskCategory category) {
        return tasks.stream()
                .filter(t -> t.getCategory() == category)
                .collect(Collectors.toList());
    }

    /**
     * Sorts tasks by their due date (ascending: nearest due date first).
     */
    public List<Task> sortByDueDate() {
        return tasks.stream()
                .sorted(Comparator.comparing(Task::getDueDate))
                .collect(Collectors.toList());
    }

    /**
     * Sorts tasks by priority (descending: CRITICAL down to LOW).
     */
    public List<Task> sortByPriority() {
        return tasks.stream()
                .sorted((t1, t2) -> t2.getPriority().compareTo(t1.getPriority()))
                .collect(Collectors.toList());
    }

    /**
     * Identifies pending/in-progress tasks whose due dates are before today.
     */
    public List<Task> identifyOverdueTasks() {
        LocalDate today = LocalDate.now();
        return tasks.stream()
                .filter(t -> t.getStatus() != TaskStatus.COMPLETED && t.getDueDate().isBefore(today))
                .collect(Collectors.toList());
    }

    /**
     * Generates a structural summary report containing task metrics.
     */
    public String generateTaskSummary() {
        long totalTasks = tasks.size();
        
        Map<TaskStatus, Long> statusCounts = tasks.stream()
                .collect(Collectors.groupingBy(Task::getStatus, Collectors.counting()));
        
        Map<TaskPriority, Long> priorityCounts = tasks.stream()
                .collect(Collectors.groupingBy(Task::getPriority, Collectors.counting()));
                
        long overdueCount = identifyOverdueTasks().size();

        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("             TASK SUMMARY REPORT         \n");
        sb.append("=========================================\n");
        sb.append(String.format("Total Tasks Managed: %d\n", totalTasks));
        sb.append(String.format("Overdue Tasks Alert: %d\n", overdueCount));
        sb.append("-----------------------------------------\n");
        sb.append("Breakdown by Status:\n");
        for (TaskStatus status : TaskStatus.values()) {
            sb.append(String.format("  %-12s: %d\n", status.name(), statusCounts.getOrDefault(status, 0L)));
        }
        sb.append("-----------------------------------------\n");
        sb.append("Breakdown by Priority:\n");
        for (TaskPriority priority : TaskPriority.values()) {
            sb.append(String.format("  %-12s: %d\n", priority.name(), priorityCounts.getOrDefault(priority, 0L)));
        }
        sb.append("=========================================");
        
        return sb.toString();
    }

    /**
     * Helper to find a task by ID or throw TaskNotFoundException.
     */
    private Task findById(String id) {
        return tasks.stream()
                .filter(t -> t.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElseThrow(() -> new TaskNotFoundException("Task with ID '" + id + "' was not found in the system."));
    }

    /**
     * Auto-generates sequential IDs starting from T-1001, surviving deletions.
     */
    private synchronized String generateNextId() {
        int maxId = 1000;
        for (Task task : tasks) {
            String taskId = task.getId();
            if (taskId != null && taskId.startsWith("T-")) {
                try {
                    int numericPart = Integer.parseInt(taskId.substring(2));
                    if (numericPart > maxId) {
                        maxId = numericPart;
                    }
                } catch (NumberFormatException ignored) {
                    // Ignore malformed IDs when generating sequences
                }
            }
        }
        return "T-" + (maxId + 1);
    }
}
