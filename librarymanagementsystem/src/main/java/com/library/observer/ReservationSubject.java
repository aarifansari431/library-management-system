package com.library.observer;

import com.library.model.Reservation;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

/**
 * Observable subject that manages and notifies observers about reservation events.
 * Implements the Subject part of the Observer pattern.
 */
@Component
public class ReservationSubject {
    
    private final List<ReservationObserver> observers = new ArrayList<>();
    
    /**
     * Register an observer.
     */
    public void attach(ReservationObserver observer) {
        observers.add(observer);
    }
    
    /**
     * Unregister an observer.
     */
    public void detach(ReservationObserver observer) {
        observers.remove(observer);
    }
    
    /**
     * Notify all observers that a reserved book is available.
     */
    public void notifyBookAvailable(Reservation reservation) {
        observers.forEach(observer -> observer.onBookAvailable(reservation));
    }
    
    /**
     * Notify all observers that a reservation is expiring.
     */
    public void notifyReservationExpiring(Reservation reservation) {
        observers.forEach(observer -> observer.onReservationExpiring(reservation));
    }
    
    /**
     * Notify all observers that a reservation is cancelled.
     */
    public void notifyReservationCancelled(Reservation reservation) {
        observers.forEach(observer -> observer.onReservationCancelled(reservation));
    }
}
