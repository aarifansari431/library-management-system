package com.library.observer;

import com.library.model.Reservation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Concrete Observer implementation for notifying patrons.
 * Demonstrates the Observer design pattern.
 */
@Slf4j
@Component
public class NotificationObserver implements ReservationObserver {
    
    /**
     * Send notification when a reserved book becomes available.
     */
    @Override
    public void onBookAvailable(Reservation reservation) {
        String message = String.format(
            "Dear %s, the book '%s' (ISBN: %s) you reserved is now available for pickup at our library!",
            reservation.getPatron().getFullName(),
            reservation.getBook().getTitle(),
            reservation.getBook().getIsbn()
        );
        sendNotification(reservation.getPatron().getEmail(), message);
    }
    
    /**
     * Send notification when a reservation is about to expire.
     */
    @Override
    public void onReservationExpiring(Reservation reservation) {
        String message = String.format(
            "Dear %s, your reservation for '%s' is expiring on %s. Please pick it up before it expires!",
            reservation.getPatron().getFullName(),
            reservation.getBook().getTitle(),
            reservation.getExpirationDate()
        );
        sendNotification(reservation.getPatron().getEmail(), message);
    }
    
    /**
     * Send notification when a reservation is cancelled.
     */
    @Override
    public void onReservationCancelled(Reservation reservation) {
        String message = String.format(
            "Dear %s, your reservation for '%s' has been cancelled.",
            reservation.getPatron().getFullName(),
            reservation.getBook().getTitle()
        );
        sendNotification(reservation.getPatron().getEmail(), message);
    }
    
    /**
     * Send notification to patron email.
     * In a real system, this would integrate with an email service.
     */
    private void sendNotification(String email, String message) {
        log.info("Sending notification to: {} - Message: {}", email, message);
        // In production, integrate with email service like SendGrid, AWS SES, etc.
    }
}
