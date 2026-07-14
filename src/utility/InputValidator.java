package utility;

import exception.InvalidTaskDataException;
import java.time.LocalDate;

/**
 * Utility class to validate console inputs and task data.
 */
public class InputValidator {

    /**
     * Validates task title. Must not be null or empty, and must not exceed 100 characters.
     *
     * @param title Title of the task.
     * @throws InvalidTaskDataException if title is invalid.
     */
    public static void validateTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new InvalidTaskDataException("Task title cannot be empty or only whitespace.");
        }
        if (title.length() > 100) {
            throw new InvalidTaskDataException("Task title cannot exceed 100 characters. Current length: " + title.length());
        }
    }

    /**
     * Validates task due date. Must not be null.
     * For new tasks, the due date must not be in the past.
     *
     * @param date The date to validate.
     * @param isNewTask True if validating a new task creation, false if updating.
     * @throws InvalidTaskDataException if date is invalid.
     */
    public static void validateDate(LocalDate date, boolean isNewTask) {
        if (date == null) {
            throw new InvalidTaskDataException("Due date cannot be null.");
        }
        if (isNewTask && date.isBefore(LocalDate.now())) {
            throw new InvalidTaskDataException("Due date cannot be in the past for new tasks. Today is " + LocalDate.now());
        }
    }

    /**
     * Validates a numeric menu selection.
     *
     * @param choice The user input selection.
     * @param min Minimum valid option.
     * @param max Maximum valid option.
     * @throws InvalidTaskDataException if choice is out of range.
     */
    public static void validateMenuChoice(int choice, int min, int max) {
        if (choice < min || choice > max) {
            throw new InvalidTaskDataException("Invalid choice. Please select a number between " + min + " and " + max + ".");
        }
    }

    /**
     * Safely maps a 1-based numeric choice to an enum value.
     *
     * @param choice The user selection (1-based index).
     * @param values The array of enum values (e.g. TaskPriority.values()).
     * @param <T> The enum type.
     * @return The corresponding enum value.
     * @throws InvalidTaskDataException if choice is out of bounds.
     */
    public static <T extends Enum<T>> T validateEnumChoice(int choice, T[] values) {
        if (choice < 1 || choice > values.length) {
            throw new InvalidTaskDataException("Invalid choice (" + choice + "). Selection must be between 1 and " + values.length + ".");
        }
        return values[choice - 1];
    }
}
