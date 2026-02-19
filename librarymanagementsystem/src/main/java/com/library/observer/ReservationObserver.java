package com.library.observer;

import com.library.model.Reservation;

/**
 * Observer interface for implementing the Observer pattern.
 * Used for the Notification System feature.
 */
public interface ReservationObserver {
    
    /**
     * Called when a reserved book becomes available.
     */
    void onBookAvailable(Reservation reservation);
    
    /**
     * Called when a reservation is about to expire.
     */
    void onReservationExpiring(Reservation reservation);
    
    /**
     * Called when a reservation is cancelled.
     */
    void onReservationCancelled(Reservation reservation);
}
