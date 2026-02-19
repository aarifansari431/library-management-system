package com.library.controller;

import com.library.model.Book;
import com.library.service.BookService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * REST Controller for Book Management operations.
 * Provides endpoints for CRUD operations and search functionality.
 */
@Slf4j
@RestController
@RequestMapping("/api/books")
public class BookController {
    
    private final BookService bookService;
    
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }
    
    @PostMapping
    public ResponseEntity<Book> addBook(
            @RequestParam String title,
            @RequestParam String author,
            @RequestParam String isbn,
            @RequestParam Integer publicationYear,
            @RequestParam String description,
            @RequestParam String genre,
            @RequestParam Integer totalCopies,
            @RequestParam Long branchId) {
        log.info("POST /api/books - Adding new book: {}", title);
        Book book = bookService.addBook(title, author, isbn, publicationYear, description, genre, totalCopies, branchId);
        return ResponseEntity.status(HttpStatus.CREATED).body(book);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBook(@PathVariable Long id) {
        log.info("GET /api/books/{} - Getting book", id);
        Book book = bookService.getBookById(id);
        return ResponseEntity.ok(book);
    }
    
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        log.info("GET /api/books - Getting all books");
        List<Book> books = bookService.getAvailableBooks();
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/search/title")
    public ResponseEntity<List<Book>> searchByTitle(@RequestParam String title) {
        log.info("GET /api/books/search/title - Searching by title: {}", title);
        List<Book> books = bookService.searchByTitle(title);
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/search/author")
    public ResponseEntity<List<Book>> searchByAuthor(@RequestParam String author) {
        log.info("GET /api/books/search/author - Searching by author: {}", author);
        List<Book> books = bookService.searchByAuthor(author);
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/search/isbn")
    public ResponseEntity<Book> searchByIsbn(@RequestParam String isbn) {
        log.info("GET /api/books/search/isbn - Searching by ISBN: {}", isbn);
        Book book = bookService.searchByIsbn(isbn);
        return ResponseEntity.ok(book);
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Book>> searchBooks(@RequestParam String keyword) {
        log.info("GET /api/books/search - Searching with keyword: {}", keyword);
        List<Book> books = bookService.searchBooks(keyword);
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<Book>> getByGenre(@PathVariable String genre) {
        log.info("GET /api/books/genre/{} - Getting books by genre", genre);
        List<Book> books = bookService.findByGenre(genre);
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/branch/{branchId}")
    public ResponseEntity<List<Book>> getBooksInBranch(@PathVariable Long branchId) {
        log.info("GET /api/books/branch/{} - Getting books in branch", branchId);
        List<Book> books = bookService.getBooksInBranch(branchId);
        return ResponseEntity.ok(books);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(
            @PathVariable Long id,
            @RequestParam String title,
            @RequestParam String author,
            @RequestParam String description,
            @RequestParam String genre) {
        log.info("PUT /api/books/{} - Updating book", id);
        Book book = bookService.updateBook(id, title, author, description, genre);
        return ResponseEntity.ok(book);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        log.info("DELETE /api/books/{} - Deleting book", id);
        bookService.removeBook(id);
        return ResponseEntity.noContent().build();
    }
    
    @PostMapping("/{bookId}/transfer")
    public ResponseEntity<Book> transferBook(
            @PathVariable Long bookId,
            @RequestParam Long targetBranchId) {
        log.info("POST /api/books/{}/transfer - Transferring book to branch {}", bookId, targetBranchId);
        Book book = bookService.transferBookBetweenBranches(bookId, targetBranchId);
        return ResponseEntity.ok(book);
    }
}
