package com.library.controller;

import com.library.model.Book;
import com.library.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * REST Controller for Book Management operations.
 * Provides endpoints for CRUD operations and search functionality.
 */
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
        Book book = bookService.addBook(title, author, isbn, publicationYear, description, genre, totalCopies, branchId);
        return ResponseEntity.status(HttpStatus.CREATED).body(book);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBook(@PathVariable Long id) {
        Book book = bookService.getBookById(id);
        return ResponseEntity.ok(book);
    }
    
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> books = bookService.getAvailableBooks();
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/search/title")
    public ResponseEntity<List<Book>> searchByTitle(@RequestParam String title) {
        List<Book> books = bookService.searchByTitle(title);
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/search/author")
    public ResponseEntity<List<Book>> searchByAuthor(@RequestParam String author) {
        List<Book> books = bookService.searchByAuthor(author);
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/search/isbn")
    public ResponseEntity<Book> searchByIsbn(@RequestParam String isbn) {
        Book book = bookService.searchByIsbn(isbn);
        return ResponseEntity.ok(book);
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Book>> searchBooks(@RequestParam String keyword) {
        List<Book> books = bookService.searchBooks(keyword);
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<Book>> getByGenre(@PathVariable String genre) {
        List<Book> books = bookService.findByGenre(genre);
        return ResponseEntity.ok(books);
    }
    
    @GetMapping("/branch/{branchId}")
    public ResponseEntity<List<Book>> getBooksInBranch(@PathVariable Long branchId) {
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
        Book book = bookService.updateBook(id, title, author, description, genre);
        return ResponseEntity.ok(book);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.removeBook(id);
        return ResponseEntity.noContent().build();
    }
    
    @PostMapping("/{bookId}/transfer")
    public ResponseEntity<Book> transferBook(
            @PathVariable Long bookId,
            @RequestParam Long targetBranchId) {
        Book book = bookService.transferBookBetweenBranches(bookId, targetBranchId);
        return ResponseEntity.ok(book);
    }
}
