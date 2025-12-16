package exception;

// Custom checked exception
public class FileFormatException extends Exception {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	// Default constructor
    public FileFormatException() {
        super("File format is invalid.");
    }

    // Constructor with custom message
    public FileFormatException(String message) {
        super(message);
    }
}
