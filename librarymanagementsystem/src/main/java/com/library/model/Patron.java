package com.library.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.*;

/**
 * Patron entity representing a library member.
 * Demonstrates encapsulation and follows OOP principles.
 */
@Entity
@Table(name = "patrons")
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
    
    public Patron() {
        this.borrowingRecords = new ArrayList<>();
        this.reservations = new ArrayList<>();
        this.preferredGenres = new HashSet<>();
    }
    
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
    
    public String getFullName() {
        return firstName + " " + lastName;
    }
    
    public void addPreferredGenre(String genre) {
        preferredGenres.add(genre);
    }
    
    public void removePreferredGenre(String genre) {
        preferredGenres.remove(genre);
    }
    
    public long getCurrentBorrowCount() {
        return borrowingRecords.stream()
            .filter(record -> record.getReturnDate() == null)
            .count();
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getMemberId() { return memberId; }
    public void setMemberId(String memberId) { this.memberId = memberId; }
    public MembershipStatus getMembershipStatus() { return membershipStatus; }
    public void setMembershipStatus(MembershipStatus membershipStatus) { this.membershipStatus = membershipStatus; }
    public LocalDateTime getJoinedDate() { return joinedDate; }
    public void setJoinedDate(LocalDateTime joinedDate) { this.joinedDate = joinedDate; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public List<BorrowingRecord> getBorrowingRecords() { return borrowingRecords; }
    public void setBorrowingRecords(List<BorrowingRecord> borrowingRecords) { this.borrowingRecords = borrowingRecords; }
    public List<Reservation> getReservations() { return reservations; }
    public void setReservations(List<Reservation> reservations) { this.reservations = reservations; }
    public Set<String> getPreferredGenres() { return preferredGenres; }
    public void setPreferredGenres(Set<String> preferredGenres) { this.preferredGenres = preferredGenres; }

    @Override
    public String toString() {
        return "Patron{" + "id=" + id + ", firstName='" + firstName + '\'' + ", lastName='" + lastName + '\'' + 
               ", email='" + email + '\'' + ", memberId='" + memberId + '\'' + 
               ", membershipStatus=" + membershipStatus + '}';
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String firstName, lastName, email, phone, address, memberId;
        private MembershipStatus membershipStatus;
        private LocalDateTime joinedDate, createdAt, updatedAt;
        private List<BorrowingRecord> borrowingRecords = new ArrayList<>();
        private List<Reservation> reservations = new ArrayList<>();
        private Set<String> preferredGenres = new HashSet<>();
        
        public Builder id(Long id) { this.id = id; return this; }
        public Builder firstName(String firstName) { this.firstName = firstName; return this; }
        public Builder lastName(String lastName) { this.lastName = lastName; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder phone(String phone) { this.phone = phone; return this; }
        public Builder address(String address) { this.address = address; return this; }
        public Builder memberId(String memberId) { this.memberId = memberId; return this; }
        public Builder membershipStatus(MembershipStatus membershipStatus) { this.membershipStatus = membershipStatus; return this; }
        public Builder joinedDate(LocalDateTime joinedDate) { this.joinedDate = joinedDate; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public Builder borrowingRecords(List<BorrowingRecord> borrowingRecords) { this.borrowingRecords = borrowingRecords; return this; }
        public Builder reservations(List<Reservation> reservations) { this.reservations = reservations; return this; }
        public Builder preferredGenres(Set<String> preferredGenres) { this.preferredGenres = preferredGenres; return this; }
        
        public Patron build() {
            Patron patron = new Patron();
            patron.id = this.id;
            patron.firstName = this.firstName;
            patron.lastName = this.lastName;
            patron.email = this.email;
            patron.phone = this.phone;
            patron.address = this.address;
            patron.memberId = this.memberId;
            patron.membershipStatus = this.membershipStatus;
            patron.joinedDate = this.joinedDate;
            patron.createdAt = this.createdAt;
            patron.updatedAt = this.updatedAt;
            patron.borrowingRecords = this.borrowingRecords;
            patron.reservations = this.reservations;
            patron.preferredGenres = this.preferredGenres;
            return patron;
        }
    }
}
