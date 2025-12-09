/**
 * Custom exception for invalid seat numbers
 */
public class InvalidSeatException extends Exception {
    /**
     * Default constructor
     */
    public InvalidSeatException() {
        super();
    }
    
    /**
     * Constructor with message
     * @param message the exception message
     */
    public InvalidSeatException(String message) {
        super(message);
    }
}