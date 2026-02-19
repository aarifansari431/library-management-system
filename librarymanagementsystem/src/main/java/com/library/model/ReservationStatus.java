package com.library.model;

/**
 * Enum representing the status of a reservation.
 */
public enum ReservationStatus {
    PENDING,
    READY_FOR_PICKUP,
    PICKED_UP,
    EXPIRED,
    CANCELLED
}
