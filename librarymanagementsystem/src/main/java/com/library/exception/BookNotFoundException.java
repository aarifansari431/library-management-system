package com.library.exception;

/**
 * Exception thrown when a book is not found.
 */
public class BookNotFoundException extends RuntimeException {
    
    public BookNotFoundException(String message) {
        super(message);
    }
    
    public BookNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public static BookNotFoundException withId(Long id) {
        return new BookNotFoundException("Book not found with id: " + id);
    }
    
    public static BookNotFoundException withIsbn(String isbn) {
        return new BookNotFoundException("Book not found with ISBN: " + isbn);
    }
}
