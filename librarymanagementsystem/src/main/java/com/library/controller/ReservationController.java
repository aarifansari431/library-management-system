package com.library.controller;

import com.library.model.Reservation;
import com.library.service.ReservationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * REST Controller for Reservation System operations.
 * Provides endpoints for book reservations, queue management, and notifications.
 */
@Slf4j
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
        log.info("POST /api/reservations - Patron {} reserving book {}", patronId, bookId);
        Reservation reservation = reservationService.reserveBook(patronId, bookId);
        return ResponseEntity.status(HttpStatus.CREATED).body(reservation);
    }
    
    @GetMapping("/patron/{patronId}")
    public ResponseEntity<List<Reservation>> getPatronReservations(@PathVariable Long patronId) {
        log.info("GET /api/reservations/patron/{} - Getting patron reservations", patronId);
        List<Reservation> reservations = reservationService.getPatronReservations(patronId);
        return ResponseEntity.ok(reservations);
    }
    
    @GetMapping("/patron/{patronId}/active")
    public ResponseEntity<List<Reservation>> getActiveReservations(@PathVariable Long patronId) {
        log.info("GET /api/reservations/patron/{}/active - Getting active reservations", patronId);
        List<Reservation> reservations = reservationService.getActiveReservations(patronId);
        return ResponseEntity.ok(reservations);
    }
    
    @GetMapping("/book/{bookId}")
    public ResponseEntity<List<Reservation>> getBookReservations(@PathVariable Long bookId) {
        log.info("GET /api/reservations/book/{} - Getting reservations for book", bookId);
        List<Reservation> reservations = reservationService.getBookReservations(bookId);
        return ResponseEntity.ok(reservations);
    }
    
    @GetMapping("/book/{bookId}/pending-count")
    public ResponseEntity<Long> getPendingReservationCount(@PathVariable Long bookId) {
        log.info("GET /api/reservations/book/{}/pending-count - Getting pending reservation count", bookId);
        long count = reservationService.countPendingReservations(bookId);
        return ResponseEntity.ok(count);
    }
    
    @PostMapping("/{reservationId}/ready")
    public ResponseEntity<Void> markReservationReady(@PathVariable Long reservationId) {
        log.info("POST /api/reservations/{}/ready - Marking reservation as ready", reservationId);
        reservationService.markReservationReady(reservationId);
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/{reservationId}/pickup")
    public ResponseEntity<Void> markReservationPickedUp(@PathVariable Long reservationId) {
        log.info("POST /api/reservations/{}/pickup - Marking reservation as picked up", reservationId);
        reservationService.markReservationPickedUp(reservationId);
        return ResponseEntity.ok().build();
    }
    
    @DeleteMapping("/{reservationId}")
    public ResponseEntity<Void> cancelReservation(@PathVariable Long reservationId) {
        log.info("DELETE /api/reservations/{} - Cancelling reservation", reservationId);
        reservationService.cancelReservation(reservationId);
        return ResponseEntity.noContent().build();
    }
    
    @PostMapping("/process/{bookId}")
    public ResponseEntity<Reservation> processNextReservation(@PathVariable Long bookId) {
        log.info("POST /api/reservations/process/{} - Processing next reservation for book", bookId);
        Reservation reservation = reservationService.processNextReservation(bookId);
        return ResponseEntity.ok(reservation);
    }
}
