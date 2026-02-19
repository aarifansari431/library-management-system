package com.library.exception;

/**
 * Exception thrown when a book is not available for borrowing.
 */
public class BookNotAvailableException extends RuntimeException {
    
    public BookNotAvailableException(String message) {
        super(message);
    }
    
    public BookNotAvailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
