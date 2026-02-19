package com.library.repository;

import com.library.model.Reservation;
import com.library.model.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Reservation entity.
 * Extends JpaRepository for CRUD operations and custom queries.
 */
@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    
    List<Reservation> findByPatronId(Long patronId);
    
    List<Reservation> findByBookId(Long bookId);
    
    List<Reservation> findByStatus(ReservationStatus status);
    
    @Query("SELECT r FROM Reservation r WHERE r.book.id = :bookId AND r.status = 'PENDING' ORDER BY r.queuePosition ASC")
    List<Reservation> findPendingReservationsByBookIdOrderedByQueue(@Param("bookId") Long bookId);
    
    @Query("SELECT r FROM Reservation r WHERE r.patron.id = :patronId AND r.status IN ('PENDING', 'READY_FOR_PICKUP')")
    List<Reservation> findActiveReservationsByPatronId(@Param("patronId") Long patronId);
    
    Optional<Reservation> findFirstByBookIdAndStatusOrderByQueuePositionAsc(Long bookId, ReservationStatus status);
    
    long countByBookIdAndStatus(Long bookId, ReservationStatus status);
}
