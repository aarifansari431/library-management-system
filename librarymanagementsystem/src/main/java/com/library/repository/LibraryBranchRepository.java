package com.library.repository;

import com.library.model.LibraryBranch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

/**
 * Repository interface for LibraryBranch entity.
 * Extends JpaRepository for CRUD operations and custom queries.
 */
@Repository
public interface LibraryBranchRepository extends JpaRepository<LibraryBranch, Long> {
    
    Optional<LibraryBranch> findByBranchName(String branchName);
    
    List<LibraryBranch> findByCity(String city);
    
    List<LibraryBranch> findByState(String state);
}
