package com.library.service;

import com.library.model.*;
import com.library.repository.BookRepository;
import com.library.repository.LibraryBranchRepository;
import com.library.exception.BookNotFoundException;
import com.library.exception.LibraryBranchNotFoundException;
import com.library.factory.BookFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * Service class for Book Management operations.
 * Implements SOLID principles (Single Responsibility, Dependency Inversion).
 * Demonstrates encapsulation and business logic separation.
 */
@Slf4j
@Service
@Transactional
public class BookService {
    
    private final BookRepository bookRepository;
    private final LibraryBranchRepository libraryBranchRepository;
    
    public BookService(BookRepository bookRepository, LibraryBranchRepository libraryBranchRepository) {
        this.bookRepository = bookRepository;
        this.libraryBranchRepository = libraryBranchRepository;
    }
    
    /**
     * Add a new book to the library inventory.
     */
    public Book addBook(String title, String author, String isbn, Integer publicationYear, 
                       String description, String genre, Integer totalCopies, Long branchId) {
        log.info("Adding new book: {} by {} (ISBN: {})", title, author, isbn);
        
        LibraryBranch branch = libraryBranchRepository.findById(branchId)
            .orElseThrow(() -> LibraryBranchNotFoundException.withId(branchId));
        
        Book book = BookFactory.createBook(title, author, isbn, publicationYear, 
                                          description, genre, totalCopies, branch);
        
        return bookRepository.save(book);
    }
    
    /**
     * Update an existing book's information.
     */
    public Book updateBook(Long bookId, String title, String author, String description, 
                          String genre) {
        log.info("Updating book with id: {}", bookId);
        
        Book book = bookRepository.findById(bookId)
            .orElseThrow(() -> BookNotFoundException.withId(bookId));
        
        book.setTitle(title);
        book.setAuthor(author);
        book.setDescription(description);
        book.setGenre(genre);
        
        return bookRepository.save(book);
    }
    
    /**
     * Remove a book from the library inventory.
     */
    public void removeBook(Long bookId) {
        log.info("Removing book with id: {}", bookId);
        
        Book book = bookRepository.findById(bookId)
            .orElseThrow(() -> BookNotFoundException.withId(bookId));
        
        bookRepository.delete(book);
    }
    
    /**
     * Search for books by title.
     */
    public List<Book> searchByTitle(String title) {
        log.debug("Searching books by title: {}", title);
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }
    
    /**
     * Search for books by author.
     */
    public List<Book> searchByAuthor(String author) {
        log.debug("Searching books by author: {}", author);
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }
    
    /**
     * Search for books by ISBN.
     */
    public Book searchByIsbn(String isbn) {
        log.debug("Searching book by ISBN: {}", isbn);
        return bookRepository.findByIsbn(isbn)
            .orElseThrow(() -> BookNotFoundException.withIsbn(isbn));
    }
    
    /**
     * Perform comprehensive search across multiple fields.
     */
    public List<Book> searchBooks(String keyword) {
        log.debug("Searching books with keyword: {}", keyword);
        return bookRepository.searchBooks(keyword);
    }
    
    /**
     * Find books by genre.
     */
    public List<Book> findByGenre(String genre) {
        log.debug("Finding books by genre: {}", genre);
        return bookRepository.findByGenreIgnoreCase(genre);
    }
    
    /**
     * Get all books in a specific branch.
     */
    public List<Book> getBooksInBranch(Long branchId) {
        log.debug("Getting all books in branch: {}", branchId);
        return bookRepository.findByBranchId(branchId);
    }
    
    /**
     * Get all available books.
     */
    public List<Book> getAvailableBooks() {
        log.debug("Getting all available books");
        return bookRepository.findByAvailableCopiesGreaterThan(0);
    }
    
    /**
     * Get a book by ID.
     */
    public Book getBookById(Long bookId) {
        log.debug("Getting book with id: {}", bookId);
        return bookRepository.findById(bookId)
            .orElseThrow(() -> BookNotFoundException.withId(bookId));
    }
    
    /**
     * Transfer a book from one branch to another.
     */
    public Book transferBookBetweenBranches(Long bookId, Long targetBranchId) {
        log.info("Transferring book {} to branch {}", bookId, targetBranchId);
        
        Book book = getBookById(bookId);
        LibraryBranch targetBranch = libraryBranchRepository.findById(targetBranchId)
            .orElseThrow(() -> LibraryBranchNotFoundException.withId(targetBranchId));
        
        book.setBranch(targetBranch);
        return bookRepository.save(book);
    }
}
