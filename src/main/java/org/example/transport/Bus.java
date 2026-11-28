package org.example.transport;

/** Автобус може перевозити будь-яких пасажирів. */
public class Bus<P extends Passenger> extends Vehicle<P> {
    public Bus(int maxSeats) {
        super(maxSeats);
    }
}
