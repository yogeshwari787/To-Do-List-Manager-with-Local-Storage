package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a single Task in the system.
 * Handles data encapsulation and CSV parsing/formatting logic.
 */
public class Task {
    private String id;
    private String title;
    private String description;
    private TaskPriority priority;
    private TaskCategory category;
    private TaskStatus status;
    private LocalDate dueDate;
    private LocalDate createdDate;
    private LocalDate completedDate; // Nullable until task is completed

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    /**
     * Default constructor for creating a new Task.
     */
    public Task(String id, String title, String description, TaskPriority priority, 
                TaskCategory category, TaskStatus status, LocalDate dueDate, 
                LocalDate createdDate, LocalDate completedDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.category = category;
        this.status = status;
        this.dueDate = dueDate;
        this.createdDate = createdDate;
        this.completedDate = completedDate;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskPriority getPriority() {
        return priority;
    }

    public void setPriority(TaskPriority priority) {
        this.priority = priority;
    }

    public TaskCategory getCategory() {
        return category;
    }

    public void setCategory(TaskCategory category) {
        this.category = category;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDate getCompletedDate() {
        return completedDate;
    }

    public void setCompletedDate(LocalDate completedDate) {
        this.completedDate = completedDate;
    }

    /**
     * Serializes this task instance into a CSV string row.
     * Escapes fields where appropriate (e.g. titles or descriptions containing commas or quotes).
     */
    public String toCsvRow() {
        return String.join(",",
                escapeCsvField(id),
                escapeCsvField(title),
                escapeCsvField(description),
                escapeCsvField(priority.name()),
                escapeCsvField(category.name()),
                escapeCsvField(status.name()),
                escapeCsvField(dueDate.format(DATE_FORMATTER)),
                escapeCsvField(createdDate.format(DATE_FORMATTER)),
                escapeCsvField(completedDate != null ? completedDate.format(DATE_FORMATTER) : "")
        );
    }

    /**
     * Parses a CSV row string and instantiates a new Task object.
     * 
     * @param csvRow Raw line of text from CSV file.
     * @return Task object.
     * @throws IllegalArgumentException If parsing fails due to format errors.
     */
    public static Task fromCsvRow(String csvRow) {
        List<String> fields = parseCsvLine(csvRow);
        if (fields.size() < 8) {
            throw new IllegalArgumentException("Insufficient fields in CSV row. Expected at least 8 fields, got: " + fields.size());
        }

        String id = fields.get(0);
        String title = fields.get(1);
        String description = fields.get(2);
        TaskPriority priority = TaskPriority.valueOf(fields.get(3).toUpperCase());
        TaskCategory category = TaskCategory.valueOf(fields.get(4).toUpperCase());
        TaskStatus status = TaskStatus.valueOf(fields.get(5).toUpperCase());
        LocalDate dueDate = LocalDate.parse(fields.get(6), DATE_FORMATTER);
        LocalDate createdDate = LocalDate.parse(fields.get(7), DATE_FORMATTER);
        
        LocalDate completedDate = null;
        if (fields.size() >= 9 && !fields.get(8).trim().isEmpty()) {
            completedDate = LocalDate.parse(fields.get(8), DATE_FORMATTER);
        }

        return new Task(id, title, description, priority, category, status, dueDate, createdDate, completedDate);
    }

    /**
     * Escapes special CSV characters in a field.
     */
    private static String escapeCsvField(String field) {
        if (field == null) {
            return "";
        }
        boolean needsQuotes = field.contains(",") || field.contains("\"") || field.contains("\n") || field.contains("\r");
        String escaped = field.replace("\"", "\"\"");
        if (needsQuotes) {
            return "\"" + escaped + "\"";
        }
        return escaped;
    }

    /**
     * Parses a single CSV line, respecting quoted values.
     */
    private static List<String> parseCsvLine(String line) {
        List<String> result = new ArrayList<>();
        StringBuilder currentField = new StringBuilder();
        boolean inQuotes = false;
        
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    currentField.append('"');
                    i++; // skip next quote
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (c == ',' && !inQuotes) {
                result.add(currentField.toString());
                currentField.setLength(0);
            } else {
                currentField.append(c);
            }
        }
        result.add(currentField.toString());
        return result;
    }

    @Override
    public String toString() {
        String colorCode;
        switch (priority) {
            case CRITICAL:
                colorCode = "\u001B[31;1m"; // Bold Red
                break;
            case HIGH:
                colorCode = "\u001B[31m"; // Red
                break;
            case MEDIUM:
                colorCode = "\u001B[33m"; // Yellow
                break;
            case LOW:
            default:
                colorCode = "\u001B[32m"; // Green
                break;
        }
        String resetCode = "\u001B[0m";

        return String.format(
            "┌────────────────────────────────────────────────────────┐\n" +
            "│ ID: %-51s│\n" +
            "│ Title: %-48s│\n" +
            "│ Status: %-47s│\n" +
            "│ Category: %-45s│\n" +
            "│ Priority: " + colorCode + "%-45s" + resetCode + "│\n" +
            "│ Due Date: %-45s│\n" +
            "│ Created: %-46s│\n" +
            "│ Completed: %-44s│\n" +
            "├────────────────────────────────────────────────────────┤\n" +
            "│ Description: %-42s│\n" +
            "└────────────────────────────────────────────────────────┘",
            id,
            truncate(title, 48),
            status,
            category,
            priority,
            dueDate,
            createdDate,
            (completedDate != null ? completedDate : "N/A"),
            truncate(description, 42)
        );
    }

    private String truncate(String text, int maxLength) {
        if (text == null) return "";
        if (text.length() <= maxLength) return text;
        return text.substring(0, maxLength - 3) + "...";
    }
}
