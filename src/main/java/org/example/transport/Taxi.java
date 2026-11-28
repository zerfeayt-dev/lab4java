package org.example.transport;

/** Таксі може перевозити будь-яких пасажирів. */
public class Taxi<P extends Passenger> extends Vehicle<P> {
    public Taxi(int maxSeats) {
        super(maxSeats);
    }
}
