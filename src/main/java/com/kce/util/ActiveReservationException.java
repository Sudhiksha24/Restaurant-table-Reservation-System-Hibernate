package com.kce.util;

public class ActiveReservationException extends Exception {

    public ActiveReservationException(String msg) {
        super(msg);
    }

    public String toString() {
        return "Active Reservation Exists: " + getMessage();
    }
}
