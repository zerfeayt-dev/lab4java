package org.example.transport;

import java.util.ArrayList;
import java.util.List;

/**
 * Базовий транспортний засіб. Тип пасажирів обмежується параметром P.
 */
public abstract class Vehicle<P extends Passenger> {
    private final int maxSeats;
    private final List<P> passengers = new ArrayList<>();

    protected Vehicle(int maxSeats) {
        if (maxSeats <= 0) {
            throw new IllegalArgumentException("Кількість місць має бути > 0");
        }
        this.maxSeats = maxSeats;
    }

    public int getMaxSeats() {
        return maxSeats;
    }

    public int getOccupiedSeats() {
        return passengers.size();
    }

    /** Посадка пасажира. */
    public void board(P passenger) {
        if (passengers.size() >= maxSeats) {
            throw new NoFreeSeatsException(
                    getClass().getSimpleName() + ": усі " + maxSeats + " місць зайнято");
        }
        passengers.add(passenger);
    }

    /** Висадка пасажира. */
    public void unboard(P passenger) {
        if (!passengers.remove(passenger)) {
            throw new PassengerNotFoundException(
                    passenger + " не знаходиться в " + getClass().getSimpleName());
        }
    }
}
