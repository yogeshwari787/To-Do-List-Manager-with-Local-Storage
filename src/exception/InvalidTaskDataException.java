package exception;

/**
 * Custom unchecked exception thrown when task validation fails.
 */
public class InvalidTaskDataException extends RuntimeException {
    
    /**
     * Constructs a new InvalidTaskDataException with the specified detail message.
     *
     * @param message the detail message.
     */
    public InvalidTaskDataException(String message) {
        super(message);
    }
}
