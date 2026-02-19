package com.library.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "borrowing_records")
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
    
    public BorrowingRecord() {}
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    public boolean isOverdue() {
        if (status == BorrowingStatus.RETURNED) return false;
        return LocalDateTime.now().isAfter(dueDate);
    }
    
    public void returnBook() {
        this.returnDate = LocalDateTime.now();
        this.status = BorrowingStatus.RETURNED;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Patron getPatron() { return patron; }
    public void setPatron(Patron patron) { this.patron = patron; }
    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }
    public LocalDateTime getBorrowingDate() { return borrowingDate; }
    public void setBorrowingDate(LocalDateTime borrowingDate) { this.borrowingDate = borrowingDate; }
    public LocalDateTime getDueDate() { return dueDate; }
    public void setDueDate(LocalDateTime dueDate) { this.dueDate = dueDate; }
    public LocalDateTime getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDateTime returnDate) { this.returnDate = returnDate; }
    public BorrowingStatus getStatus() { return status; }
    public void setStatus(BorrowingStatus status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    @Override
    public String toString() {
        return "BorrowingRecord{id=" + id + ", borrowingDate=" + borrowingDate + 
               ", dueDate=" + dueDate + ", status=" + status + '}';
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private Patron patron;
        private Book book;
        private LocalDateTime borrowingDate, dueDate, returnDate, createdAt, updatedAt;
        private BorrowingStatus status;
        
        public Builder id(Long id) { this.id = id; return this; }
        public Builder patron(Patron patron) { this.patron = patron; return this; }
        public Builder book(Book book) { this.book = book; return this; }
        public Builder borrowingDate(LocalDateTime borrowingDate) { this.borrowingDate = borrowingDate; return this; }
        public Builder dueDate(LocalDateTime dueDate) { this.dueDate = dueDate; return this; }
        public Builder returnDate(LocalDateTime returnDate) { this.returnDate = returnDate; return this; }
        public Builder status(BorrowingStatus status) { this.status = status; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        
        public BorrowingRecord build() {
            BorrowingRecord br = new BorrowingRecord();
            br.id = this.id;
            br.patron = this.patron;
            br.book = this.book;
            br.borrowingDate = this.borrowingDate;
            br.dueDate = this.dueDate;
            br.returnDate = this.returnDate;
            br.status = this.status;
            br.createdAt = this.createdAt;
            br.updatedAt = this.updatedAt;
            return br;
        }
    }
}
