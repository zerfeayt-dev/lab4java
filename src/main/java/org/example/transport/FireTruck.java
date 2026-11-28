package org.example.transport;

/** Пожежна машина – тільки пожежники. */
public class FireTruck extends Vehicle<Firefighter> {
    public FireTruck(int maxSeats) {
        super(maxSeats);
    }
}
