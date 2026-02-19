package com.library.factory;

import com.library.model.Book;
import com.library.model.BookStatus;
import com.library.model.LibraryBranch;
import lombok.extern.slf4j.Slf4j;

/**
 * Factory class for creating Book instances.
 * Implements the Factory design pattern to encapsulate object creation logic.
 */
@Slf4j
public class BookFactory {
    
    /**
     * Create a new book with default values.
     */
    public static Book createBook(String title, String author, String isbn, 
                                  Integer publicationYear, String genre, 
                                  Integer totalCopies, LibraryBranch branch) {
        log.debug("Creating book: {} by {}", title, author);
        
        Book book = Book.builder()
            .title(title)
            .author(author)
            .isbn(isbn)
            .publicationYear(publicationYear)
            .genre(genre)
            .totalCopies(totalCopies)
            .availableCopies(totalCopies)
            .status(BookStatus.AVAILABLE)
            .branch(branch)
            .build();
        
        return book;
    }
    
    /**
     * Create a new book with description.
     */
    public static Book createBook(String title, String author, String isbn, 
                                  Integer publicationYear, String description,
                                  String genre, Integer totalCopies, 
                                  LibraryBranch branch) {
        log.debug("Creating book with description: {} by {}", title, author);
        
        Book book = Book.builder()
            .title(title)
            .author(author)
            .isbn(isbn)
            .publicationYear(publicationYear)
            .description(description)
            .genre(genre)
            .totalCopies(totalCopies)
            .availableCopies(totalCopies)
            .status(BookStatus.AVAILABLE)
            .branch(branch)
            .build();
        
        return book;
    }
}
