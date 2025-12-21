package app.weatherreport.demo.exception;

public class InvalidDateRangeException extends RuntimeException {
    
    public InvalidDateRangeException(String message) {
        super(message);
    }
    
    public InvalidDateRangeException(String message, Throwable cause) {
        super(message, cause);
    }
}
