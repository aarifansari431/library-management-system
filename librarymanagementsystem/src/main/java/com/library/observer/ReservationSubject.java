package com.library.observer;

import com.library.model.Reservation;
import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Observable subject that manages and notifies observers about reservation events.
 * Implements the Subject part of the Observer pattern.
 */
@Slf4j
@Component
public class ReservationSubject {
    
    private final List<ReservationObserver> observers = new ArrayList<>();
    
    /**
     * Register an observer.
     */
    public void attach(ReservationObserver observer) {
        observers.add(observer);
        log.debug("Observer attached: {}", observer.getClass().getSimpleName());
    }
    
    /**
     * Unregister an observer.
     */
    public void detach(ReservationObserver observer) {
        observers.remove(observer);
        log.debug("Observer detached: {}", observer.getClass().getSimpleName());
    }
    
    /**
     * Notify all observers that a reserved book is available.
     */
    public void notifyBookAvailable(Reservation reservation) {
        log.debug("Notifying observers: book available - {}", reservation.getBook().getTitle());
        observers.forEach(observer -> observer.onBookAvailable(reservation));
    }
    
    /**
     * Notify all observers that a reservation is expiring.
     */
    public void notifyReservationExpiring(Reservation reservation) {
        log.debug("Notifying observers: reservation expiring - {}", reservation.getId());
        observers.forEach(observer -> observer.onReservationExpiring(reservation));
    }
    
    /**
     * Notify all observers that a reservation is cancelled.
     */
    public void notifyReservationCancelled(Reservation reservation) {
        log.debug("Notifying observers: reservation cancelled - {}", reservation.getId());
        observers.forEach(observer -> observer.onReservationCancelled(reservation));
    }
}
