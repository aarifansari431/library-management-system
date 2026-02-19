package com.library.exception;

/**
 * Exception thrown when a patron is not found.
 */
public class PatronNotFoundException extends RuntimeException {
    
    public PatronNotFoundException(String message) {
        super(message);
    }
    
    public PatronNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public static PatronNotFoundException withId(Long id) {
        return new PatronNotFoundException("Patron not found with id: " + id);
    }
    
    public static PatronNotFoundException withEmail(String email) {
        return new PatronNotFoundException("Patron not found with email: " + email);
    }
}
