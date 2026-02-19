package com.library.repository;

import com.library.model.Patron;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

/**
 * Repository interface for Patron entity.
 * Extends JpaRepository for CRUD operations and custom queries.
 */
@Repository
public interface PatronRepository extends JpaRepository<Patron, Long> {
    
    Optional<Patron> findByEmail(String email);
    
    Optional<Patron> findByMemberId(String memberId);
    
    List<Patron> findByFirstNameContainingIgnoreCase(String firstName);
    
    List<Patron> findByLastNameContainingIgnoreCase(String lastName);
}
