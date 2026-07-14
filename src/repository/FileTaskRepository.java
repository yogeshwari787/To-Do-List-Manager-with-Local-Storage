package repository;

import model.Task;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles persistence for Tasks by saving/loading from a CSV file.
 * Includes auto-creation of files/directories, error logging, and resilient parsing of corrupt rows.
 */
public class FileTaskRepository {
    private final String filePath;
    private final String logPath;

    /**
     * Constructs a repository with default file paths.
     */
    public FileTaskRepository() {
        this.filePath = "data/tasks.csv";
        this.logPath = "logs/error.log";
    }

    /**
     * Constructs a repository with custom file paths (primarily for testing).
     */
    public FileTaskRepository(String filePath, String logPath) {
        this.filePath = filePath;
        this.logPath = logPath;
    }

    /**
     * Loads tasks from the CSV file. If the file does not exist, returns an empty list.
     * Skips and logs corrupt or malformed rows without crashing the application.
     *
     * @return List of parsed Tasks.
     */
    public List<Task> loadTasks() {
        List<Task> tasks = new ArrayList<>();
        File file = new File(filePath);

        if (!file.exists()) {
            // Auto-create database folder and empty file on startup if missing
            autoCreateFile(file);
            return tasks;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            boolean isHeader = true;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (isHeader) {
                    isHeader = false; // Skip the CSV header row
                    continue;
                }
                if (line.trim().isEmpty()) {
                    continue;
                }

                try {
                    Task task = Task.fromCsvRow(line);
                    tasks.add(task);
                } catch (Exception e) {
                    logWarning("Skipping malformed row at line " + lineNumber + ": " + e.getMessage() + ". Row content: [" + line + "]");
                }
            }
        } catch (IOException e) {
            logError("Failed to read tasks database file.", e);
        }

        return tasks;
    }

    /**
     * Saves the provided list of tasks to the CSV file.
     *
     * @param tasks The list of tasks to write.
     */
    public void saveTasks(List<Task> tasks) {
        File file = new File(filePath);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            // Write CSV Header
            writer.write("id,title,description,priority,category,status,dueDate,createdDate,completedDate");
            writer.newLine();

            for (Task task : tasks) {
                writer.write(task.toCsvRow());
                writer.newLine();
            }
        } catch (IOException e) {
            logError("Failed to write tasks to database file.", e);
        }
    }

    /**
     * Creates database parent directories and the CSV file.
     */
    private void autoCreateFile(File file) {
        try {
            File parentDir = file.getParentFile();
            if (parentDir != null && !parentDir.exists()) {
                parentDir.mkdirs();
            }
            if (file.createNewFile()) {
                // Initialize new file with headers
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                    writer.write("id,title,description,priority,category,status,dueDate,createdDate,completedDate");
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            logError("Failed to auto-create CSV database file on first run.", e);
        }
    }

    /**
     * Writes warning log entries to both standard error and log file.
     */
    private void logWarning(String message) {
        System.err.println("[WARNING] " + message);
        writeLog("WARNING", message);
    }

    /**
     * Writes error log entries to both standard error and log file.
     */
    private void logError(String message, Throwable t) {
        System.err.println("[ERROR] " + message);
        String details = message + (t != null ? " | Exception: " + t.toString() : "");
        writeLog("ERROR", details);
    }

    /**
     * Appends a log line to logs/error.log.
     */
    private void writeLog(String level, String message) {
        File logFile = new File(logPath);
        File parentDir = logFile.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        try (BufferedWriter logWriter = new BufferedWriter(new FileWriter(logFile, true))) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            logWriter.write(String.format("[%s] [%s] %s", timestamp, level, message));
            logWriter.newLine();
        } catch (IOException ioEx) {
            System.err.println("[CRITICAL] Could not write logs: " + ioEx.getMessage());
        }
    }
}
