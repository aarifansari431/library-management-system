package com.library.exception;

/**
 * Exception thrown when a library branch is not found.
 */
public class LibraryBranchNotFoundException extends RuntimeException {
    
    public LibraryBranchNotFoundException(String message) {
        super(message);
    }
    
    public LibraryBranchNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public static LibraryBranchNotFoundException withId(Long id) {
        return new LibraryBranchNotFoundException("Library branch not found with id: " + id);
    }
}
