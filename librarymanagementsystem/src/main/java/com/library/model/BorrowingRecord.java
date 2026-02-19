package com.library.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

/**
 * BorrowingRecord entity representing a borrowing transaction.
 * Tracks the lending process - checkout and return of books.
 */
@Entity
@Table(name = "borrowing_records")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BorrowingRecord {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patron_id", nullable = false)
    private Patron patron;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;
    
    @Column(name = "borrowing_date", nullable = false)
    private LocalDateTime borrowingDate;
    
    @Column(name = "due_date", nullable = false)
    private LocalDateTime dueDate;
    
    @Column(name = "return_date")
    private LocalDateTime returnDate;
    
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private BorrowingStatus status;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    /**
     * Check if the borrowing record is overdue.
     */
    public boolean isOverdue() {
        if (status == BorrowingStatus.RETURNED) {
            return false;
        }
        return LocalDateTime.now().isAfter(dueDate);
    }
    
    /**
     * Retrieve the book.
     */
    public void returnBook() {
        this.returnDate = LocalDateTime.now();
        this.status = BorrowingStatus.RETURNED;
    }
}
