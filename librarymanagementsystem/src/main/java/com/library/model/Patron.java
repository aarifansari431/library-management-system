package com.library.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Patron entity representing a library member.
 * Demonstrates encapsulation and follows OOP principles.
 */
@Entity
@Table(name = "patrons")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Patron {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String firstName;
    
    @Column(nullable = false)
    private String lastName;
    
    @Column(unique = true, nullable = false)
    private String email;
    
    @Column(nullable = false)
    private String phone;
    
    @Column(nullable = false)
    private String address;
    
    @Column(unique = true, nullable = false)
    private String memberId;
    
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private MembershipStatus membershipStatus;
    
    @Column(name = "joined_date", nullable = false)
    private LocalDateTime joinedDate;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @OneToMany(mappedBy = "patron", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<BorrowingRecord> borrowingRecords = new ArrayList<>();
    
    @OneToMany(mappedBy = "patron", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Reservation> reservations = new ArrayList<>();
    
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "patron_preferences")
    private Set<String> preferredGenres = new HashSet<>();
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        joinedDate = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    /**
     * Get full name of the patron.
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    /**
     * Add preferred genre for recommendations.
     */
    public void addPreferredGenre(String genre) {
        preferredGenres.add(genre);
    }
    
    /**
     * Get count of currently borrowed books.
     */
    public long getCurrentBorrowCount() {
        return borrowingRecords.stream()
            .filter(record -> record.getReturnDate() == null)
            .count();
    }
}
