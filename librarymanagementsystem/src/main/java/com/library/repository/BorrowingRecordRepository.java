package com.library.repository;

import com.library.model.BorrowingRecord;
import com.library.model.BorrowingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for BorrowingRecord entity.
 * Extends JpaRepository for CRUD operations and custom queries.
 */
@Repository
public interface BorrowingRecordRepository extends JpaRepository<BorrowingRecord, Long> {
    
    List<BorrowingRecord> findByPatronId(Long patronId);
    
    List<BorrowingRecord> findByBookId(Long bookId);
    
    List<BorrowingRecord> findByStatus(BorrowingStatus status);
    
    @Query("SELECT br FROM BorrowingRecord br WHERE br.patron.id = :patronId AND br.status = 'ACTIVE'")
    List<BorrowingRecord> findActiveBorrowingsByPatronId(@Param("patronId") Long patronId);
    
    @Query("SELECT br FROM BorrowingRecord br WHERE br.status = 'OVERDUE' AND br.returnDate IS NULL")
    List<BorrowingRecord> findOverdueRecords();
}
