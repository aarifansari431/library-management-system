package com.library.controller;

import com.library.model.Reservation;
import com.library.service.ReservationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * REST Controller for Reservation System operations.
 * Provides endpoints for book reservations, queue management, and notifications.
 */
@RestController
@RequestMapping("/api/reservations")
public class ReservationController {
    
    private final ReservationService reservationService;
    
    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }
    
    @PostMapping
    public ResponseEntity<Reservation> reserveBook(
            @RequestParam Long patronId,
            @RequestParam Long bookId) {
        Reservation reservation = reservationService.reserveBook(patronId, bookId);
        return ResponseEntity.status(HttpStatus.CREATED).body(reservation);
    }
    
    @GetMapping("/patron/{patronId}")
    public ResponseEntity<List<Reservation>> getPatronReservations(@PathVariable Long patronId) {
        List<Reservation> reservations = reservationService.getPatronReservations(patronId);
        return ResponseEntity.ok(reservations);
    }
    
    @GetMapping("/patron/{patronId}/active")
    public ResponseEntity<List<Reservation>> getActiveReservations(@PathVariable Long patronId) {
        List<Reservation> reservations = reservationService.getActiveReservations(patronId);
        return ResponseEntity.ok(reservations);
    }
    
    @GetMapping("/book/{bookId}")
    public ResponseEntity<List<Reservation>> getBookReservations(@PathVariable Long bookId) {
        List<Reservation> reservations = reservationService.getBookReservations(bookId);
        return ResponseEntity.ok(reservations);
    }
    
    @GetMapping("/book/{bookId}/pending-count")
    public ResponseEntity<Long> getPendingReservationCount(@PathVariable Long bookId) {
        long count = reservationService.countPendingReservations(bookId);
        return ResponseEntity.ok(count);
    }
    
    @PostMapping("/{reservationId}/ready")
    public ResponseEntity<Void> markReservationReady(@PathVariable Long reservationId) {
        reservationService.markReservationReady(reservationId);
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/{reservationId}/pickup")
    public ResponseEntity<Void> markReservationPickedUp(@PathVariable Long reservationId) {
        reservationService.markReservationPickedUp(reservationId);
        return ResponseEntity.ok().build();
    }
    
    @DeleteMapping("/{reservationId}")
    public ResponseEntity<Void> cancelReservation(@PathVariable Long reservationId) {
        reservationService.cancelReservation(reservationId);
        return ResponseEntity.noContent().build();
    }
    
    @PostMapping("/process/{bookId}")
    public ResponseEntity<Reservation> processNextReservation(@PathVariable Long bookId) {
        Reservation reservation = reservationService.processNextReservation(bookId);
        return ResponseEntity.ok(reservation);
    }
}
