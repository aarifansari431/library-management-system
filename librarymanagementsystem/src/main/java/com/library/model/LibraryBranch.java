package com.library.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "library_branches")
public class LibraryBranch {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String branchName;
    
    @Column(nullable = false)
    private String address;
    
    @Column(nullable = false)
    private String phone;
    
    @Column(nullable = false)
    private String email;
    
    @Column(nullable = false)
    private String city;
    
    @Column(nullable = false)
    private String state;
    
    @Column(nullable = false)
    private String zipCode;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @OneToMany(mappedBy = "branch", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Book> books = new ArrayList<>();
    
    public LibraryBranch() {
        this.books = new ArrayList<>();
    }
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    public int getTotalBooks() {
        return books.size();
    }
    
    public int getTotalAvailableCopies() {
        return books.stream()
            .mapToInt(Book::getAvailableCopies)
            .sum();
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getBranchName() { return branchName; }
    public void setBranchName(String branchName) { this.branchName = branchName; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    public String getZipCode() { return zipCode; }
    public void setZipCode(String zipCode) { this.zipCode = zipCode; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public List<Book> getBooks() { return books; }
    public void setBooks(List<Book> books) { this.books = books; }

    @Override
    public String toString() {
        return "LibraryBranch{id=" + id + ", branchName='" + branchName + '\'' + 
               ", city='" + city + '\'' + ", state='" + state + '\'' + '}';
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String branchName, address, phone, email, city, state, zipCode;
        private LocalDateTime createdAt, updatedAt;
        private List<Book> books = new ArrayList<>();
        
        public Builder id(Long id) { this.id = id; return this; }
        public Builder branchName(String branchName) { this.branchName = branchName; return this; }
        public Builder address(String address) { this.address = address; return this; }
        public Builder phone(String phone) { this.phone = phone; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder city(String city) { this.city = city; return this; }
        public Builder state(String state) { this.state = state; return this; }
        public Builder zipCode(String zipCode) { this.zipCode = zipCode; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public Builder books(List<Book> books) { this.books = books; return this; }
        
        public LibraryBranch build() {
            LibraryBranch branch = new LibraryBranch();
            branch.id = this.id;
            branch.branchName = this.branchName;
            branch.address = this.address;
            branch.phone = this.phone;
            branch.email = this.email;
            branch.city = this.city;
            branch.state = this.state;
            branch.zipCode = this.zipCode;
            branch.createdAt = this.createdAt;
            branch.updatedAt = this.updatedAt;
            branch.books = this.books;
            return branch;
        }
    }
}
