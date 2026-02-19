package com.library.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Book entity representing a book in the library inventory.
 * Demonstrates encapsulation and follows OOP principles.
 */
@Entity
@Table(name = "books")
public class Book {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String title;
    
    @Column(nullable = false)
    private String author;
    
    @Column(unique = true, nullable = false)
    private String isbn;
    
    @Column(nullable = false)
    private Integer publicationYear;
    
    @Column(length = 1000)
    private String description;
    
    @Column(nullable = false)
    private String genre;
    
    @Column(nullable = false)
    private Integer totalCopies;
    
    @Column(nullable = false)
    private Integer availableCopies;
    
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private BookStatus status;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<BorrowingRecord> borrowingRecords = new ArrayList<>();
    
    @OneToMany(mappedBy = "book", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Reservation> reservations = new ArrayList<>();
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_id", nullable = false)
    private LibraryBranch branch;
    
    // Constructors
    public Book() {}
    
    public Book(String title, String author, String isbn, Integer publicationYear, String description,
                String genre, Integer totalCopies, Integer availableCopies, BookStatus status, LibraryBranch branch) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.description = description;
        this.genre = genre;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
        this.status = status;
        this.branch = branch;
    }
    
    // Builder-like static method for ease of use
    public static BookBuilder builder() {
        return new BookBuilder();
    }
    
    public static class BookBuilder {
        private Long id;
        private String title;
        private String author;
        private String isbn;
        private Integer publicationYear;
        private String description;
        private String genre;
        private Integer totalCopies;
        private Integer availableCopies;
        private BookStatus status;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private List<BorrowingRecord> borrowingRecords;
        private List<Reservation> reservations;
        private LibraryBranch branch;
        
        public BookBuilder id(Long id) { this.id = id; return this; }
        public BookBuilder title(String title) { this.title = title; return this; }
        public BookBuilder author(String author) { this.author = author; return this; }
        public BookBuilder isbn(String isbn) { this.isbn = isbn; return this; }
        public BookBuilder publicationYear(Integer publicationYear) { this.publicationYear = publicationYear; return this; }
        public BookBuilder description(String description) { this.description = description; return this; }
        public BookBuilder genre(String genre) { this.genre = genre; return this; }
        public BookBuilder totalCopies(Integer totalCopies) { this.totalCopies = totalCopies; return this; }
        public BookBuilder availableCopies(Integer availableCopies) { this.availableCopies = availableCopies; return this; }
        public BookBuilder status(BookStatus status) { this.status = status; return this; }
        public BookBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public BookBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public BookBuilder borrowingRecords(List<BorrowingRecord> borrowingRecords) { this.borrowingRecords = borrowingRecords; return this; }
        public BookBuilder reservations(List<Reservation> reservations) { this.reservations = reservations; return this; }
        public BookBuilder branch(LibraryBranch branch) { this.branch = branch; return this; }
        
        public Book build() {
            Book book = new Book();
            book.id = this.id;
            book.title = this.title;
            book.author = this.author;
            book.isbn = this.isbn;
            book.publicationYear = this.publicationYear;
            book.description = this.description;
            book.genre = this.genre;
            book.totalCopies = this.totalCopies;
            book.availableCopies = this.availableCopies;
            book.status = this.status;
            book.createdAt = this.createdAt;
            book.updatedAt = this.updatedAt;
            book.borrowingRecords = this.borrowingRecords != null ? this.borrowingRecords : new ArrayList<>();
            book.reservations = this.reservations != null ? this.reservations : new ArrayList<>();
            book.branch = this.branch;
            return book;
        }
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    
    public Integer getPublicationYear() {
        return publicationYear;
    }
    
    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getGenre() {
        return genre;
    }
    
    public void setGenre(String genre) {
        this.genre = genre;
    }
    
    public Integer getTotalCopies() {
        return totalCopies;
    }
    
    public void setTotalCopies(Integer totalCopies) {
        this.totalCopies = totalCopies;
    }
    
    public Integer getAvailableCopies() {
        return availableCopies;
    }
    
    public void setAvailableCopies(Integer availableCopies) {
        this.availableCopies = availableCopies;
    }
    
    public BookStatus getStatus() {
        return status;
    }
    
    public void setStatus(BookStatus status) {
        this.status = status;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    public List<BorrowingRecord> getBorrowingRecords() {
        return borrowingRecords;
    }
    
    public void setBorrowingRecords(List<BorrowingRecord> borrowingRecords) {
        this.borrowingRecords = borrowingRecords;
    }
    
    public List<Reservation> getReservations() {
        return reservations;
    }
    
    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }
    
    public LibraryBranch getBranch() {
        return branch;
    }
    
    public void setBranch(LibraryBranch branch) {
        this.branch = branch;
    }
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    /**
     * Borrow a copy of the book if available.
     */
    public boolean borrowCopy() {
        if (availableCopies > 0) {
            availableCopies--;
            if (availableCopies == 0) {
                status = BookStatus.NOT_AVAILABLE;
            }
            return true;
        }
        return false;
    }
    
    /**
     * Return a copy of the book.
     */
    public void returnCopy() {
        if (availableCopies < totalCopies) {
            availableCopies++;
            status = BookStatus.AVAILABLE;
        }
    }
    
    /**
     * Check if book has available copies.
     */
    public boolean hasAvailableCopies() {
        return availableCopies > 0;
    }
}
