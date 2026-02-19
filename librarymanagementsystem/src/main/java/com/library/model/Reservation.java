package com.library.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reservations")
public class Reservation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patron_id", nullable = false)
    private Patron patron;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;
    
    @Column(name = "reservation_date", nullable = false)
    private LocalDateTime reservationDate;
    
    @Column(name = "expiration_date")
    private LocalDateTime expirationDate;
    
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ReservationStatus status;
    
    @Column(nullable = false)
    private Integer queuePosition;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    public Reservation() {}
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        reservationDate = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    public boolean isExpired() {
        if (expirationDate == null) return false;
        return LocalDateTime.now().isAfter(expirationDate);
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Patron getPatron() { return patron; }
    public void setPatron(Patron patron) { this.patron = patron; }
    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }
    public LocalDateTime getReservationDate() { return reservationDate; }
    public void setReservationDate(LocalDateTime reservationDate) { this.reservationDate = reservationDate; }
    public LocalDateTime getExpirationDate() { return expirationDate; }
    public void setExpirationDate(LocalDateTime expirationDate) { this.expirationDate = expirationDate; }
    public ReservationStatus getStatus() { return status; }
    public void setStatus(ReservationStatus status) { this.status = status; }
    public Integer getQueuePosition() { return queuePosition; }
    public void setQueuePosition(Integer queuePosition) { this.queuePosition = queuePosition; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    @Override
    public String toString() {
        return "Reservation{id=" + id + ", status=" + status + ", queuePosition=" + queuePosition + '}';
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private Patron patron;
        private Book book;
        private LocalDateTime reservationDate, expirationDate, createdAt, updatedAt;
        private ReservationStatus status;
        private Integer queuePosition;
        
        public Builder id(Long id) { this.id = id; return this; }
        public Builder patron(Patron patron) { this.patron = patron; return this; }
        public Builder book(Book book) { this.book = book; return this; }
        public Builder reservationDate(LocalDateTime reservationDate) { this.reservationDate = reservationDate; return this; }
        public Builder expirationDate(LocalDateTime expirationDate) { this.expirationDate = expirationDate; return this; }
        public Builder status(ReservationStatus status) { this.status = status; return this; }
        public Builder queuePosition(Integer queuePosition) { this.queuePosition = queuePosition; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        
        public Reservation build() {
            Reservation res = new Reservation();
            res.id = this.id;
            res.patron = this.patron;
            res.book = this.book;
            res.reservationDate = this.reservationDate;
            res.expirationDate = this.expirationDate;
            res.status = this.status;
            res.queuePosition = this.queuePosition;
            res.createdAt = this.createdAt;
            res.updatedAt = this.updatedAt;
            return res;
        }
    }
}
