package com.library.service;

import com.library.model.*;
import com.library.repository.ReservationRepository;
import com.library.repository.BookRepository;
import com.library.repository.PatronRepository;
import com.library.observer.ReservationSubject;
import com.library.exception.BookNotFoundException;
import com.library.exception.PatronNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * Service class for Reservation System operations.
 * Handles book reservations and implements the Observer pattern for notifications.
 * Implements the Reservation System feature with notification support.
 */
@Slf4j
@Service
@Transactional
public class ReservationService {
    
    private final ReservationRepository reservationRepository;
    private final BookRepository bookRepository;
    private final PatronRepository patronRepository;
    private final ReservationSubject reservationSubject;
    
    private static final int RESERVATION_EXPIRY_DAYS = 7;
    
    public ReservationService(ReservationRepository reservationRepository,
                             BookRepository bookRepository,
                             PatronRepository patronRepository,
                             ReservationSubject reservationSubject) {
        this.reservationRepository = reservationRepository;
        this.bookRepository = bookRepository;
        this.patronRepository = patronRepository;
        this.reservationSubject = reservationSubject;
    }
    
    /**
     * Create a reservation for a book.
     */
    public Reservation reserveBook(Long patronId, Long bookId) {
        log.info("Creating reservation for patron {} and book {}", patronId, bookId);
        
        Patron patron = patronRepository.findById(patronId)
            .orElseThrow(() -> PatronNotFoundException.withId(patronId));
        
        Book book = bookRepository.findById(bookId)
            .orElseThrow(() -> BookNotFoundException.withId(bookId));
        
        // Get the queue position
        Long queuePosition = reservationRepository.countByBookIdAndStatus(bookId, ReservationStatus.PENDING) + 1;
        
        Reservation reservation = Reservation.builder()
            .patron(patron)
            .book(book)
            .status(ReservationStatus.PENDING)
            .queuePosition((int) (long) queuePosition)
            .expirationDate(LocalDateTime.now().plus(RESERVATION_EXPIRY_DAYS, ChronoUnit.DAYS))
            .build();
        
        return reservationRepository.save(reservation);
    }
    
    /**
     * Get all reservations for a patron.
     */
    public List<Reservation> getPatronReservations(Long patronId) {
        log.debug("Getting reservations for patron {}", patronId);
        return reservationRepository.findByPatronId(patronId);
    }
    
    /**
     * Get all reservations for a book.
     */
    public List<Reservation> getBookReservations(Long bookId) {
        log.debug("Getting reservations for book {}", bookId);
        return reservationRepository.findByBookId(bookId);
    }
    
    /**
     * Get active reservations for a patron.
     */
    public List<Reservation> getActiveReservations(Long patronId) {
        log.debug("Getting active reservations for patron {}", patronId);
        return reservationRepository.findActiveReservationsByPatronId(patronId);
    }
    
    /**
     * Cancel a reservation.
     */
    public void cancelReservation(Long reservationId) {
        log.info("Cancelling reservation {}", reservationId);
        
        Reservation reservation = reservationRepository.findById(reservationId)
            .orElseThrow(() -> new IllegalArgumentException("Reservation not found: " + reservationId));
        
        reservation.setStatus(ReservationStatus.CANCELLED);
        reservationRepository.save(reservation);
        
        // Notify observers
        reservationSubject.notifyReservationCancelled(reservation);
        
        // Update queue positions for remaining reservations
        updateReservationQueue(reservation.getBook().getId());
    }
    
    /**
     * Mark a reservation as ready for pickup when book becomes available.
     */
    public void markReservationReady(Long reservationId) {
        log.info("Marking reservation {} as ready for pickup", reservationId);
        
        Reservation reservation = reservationRepository.findById(reservationId)
            .orElseThrow(() -> new IllegalArgumentException("Reservation not found: " + reservationId));
        
        reservation.setStatus(ReservationStatus.READY_FOR_PICKUP);
        reservation.setExpirationDate(LocalDateTime.now().plus(RESERVATION_EXPIRY_DAYS, ChronoUnit.DAYS));
        reservationRepository.save(reservation);
        
        // Notify observers
        reservationSubject.notifyBookAvailable(reservation);
    }
    
    /**
     * Mark a reservation as picked up.
     */
    public void markReservationPickedUp(Long reservationId) {
        log.info("Marking reservation {} as picked up", reservationId);
        
        Reservation reservation = reservationRepository.findById(reservationId)
            .orElseThrow(() -> new IllegalArgumentException("Reservation not found: " + reservationId));
        
        reservation.setStatus(ReservationStatus.PICKED_UP);
        reservationRepository.save(reservation);
    }
    
    /**
     * Process reservations when a book is returned.
     */
    public Reservation processNextReservation(Long bookId) {
        log.info("Processing next reservation for book {}", bookId);
        
        return reservationRepository.findFirstByBookIdAndStatusOrderByQueuePositionAsc(
            bookId, ReservationStatus.PENDING)
            .map(reservation -> {
                markReservationReady(reservation.getId());
                return reservation;
            })
            .orElse(null);
    }
    
    /**
     * Update queue positions after a reservation is cancelled or completed.
     */
    private void updateReservationQueue(Long bookId) {
        List<Reservation> reservations = reservationRepository
            .findPendingReservationsByBookIdOrderedByQueue(bookId);
        
        for (int i = 0; i < reservations.size(); i++) {
            Reservation res = reservations.get(i);
            res.setQueuePosition(i + 1);
            reservationRepository.save(res);
        }
    }
    
    /**
     * Count the number of pending reservations for a book.
     */
    public long countPendingReservations(Long bookId) {
        return reservationRepository.countByBookIdAndStatus(bookId, ReservationStatus.PENDING);
    }
}
