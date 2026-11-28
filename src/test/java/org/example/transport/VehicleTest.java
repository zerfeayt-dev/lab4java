package org.example.transport;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehicleTest {

    @Test
    void busAcceptsAnyPassengers() {
        Bus<Passenger> bus = new Bus<>(3);
        bus.board(new Passenger("Іван"));
        bus.board(new Firefighter("Петро"));
        bus.board(new Policeman("Олег"));
        assertEquals(3, bus.getOccupiedSeats());
        assertEquals(3, bus.getMaxSeats());
    }

    @Test
    void taxiAcceptsAnyPassengers() {
        Taxi<Passenger> taxi = new Taxi<>(2);
        taxi.board(new Firefighter("Петро"));
        taxi.board(new Passenger("Іван"));
        assertEquals(2, taxi.getOccupiedSeats());
    }

    @Test
    void fireTruckAcceptsFirefighters() {
        FireTruck truck = new FireTruck(2);
        truck.board(new Firefighter("Андрій"));
        truck.board(new Firefighter("Богдан"));
        assertEquals(2, truck.getOccupiedSeats());
    }

    @Test
    void policeCarAcceptsPolicemen() {
        PoliceCar car = new PoliceCar(2);
        car.board(new Policeman("Олег"));
        assertEquals(1, car.getOccupiedSeats());
    }

    @Test
    void boardingWhenFullThrows() {
        Bus<Passenger> bus = new Bus<>(1);
        bus.board(new Passenger("Іван"));
        assertThrows(NoFreeSeatsException.class, () -> bus.board(new Passenger("Марія")));
    }

    @Test
    void unboardPassenger() {
        Bus<Passenger> bus = new Bus<>(2);
        Passenger p = new Passenger("Іван");
        bus.board(p);
        bus.unboard(p);
        assertEquals(0, bus.getOccupiedSeats());
    }

    @Test
    void unboardAbsentPassengerThrows() {
        Bus<Passenger> bus = new Bus<>(2);
        assertThrows(PassengerNotFoundException.class, () -> bus.unboard(new Passenger("Невідомий")));
    }

    @Test
    void roadCountsHumans() {
        Bus<Passenger> bus = new Bus<>(5);
        bus.board(new Passenger("Іван"));
        bus.board(new Firefighter("Петро"));

        FireTruck truck = new FireTruck(3);
        truck.board(new Firefighter("Андрій"));

        PoliceCar car = new PoliceCar(2);
        car.board(new Policeman("Олег"));
        car.board(new Policeman("Сергій"));

        Road road = new Road();
        road.addCarToRoad(bus);
        road.addCarToRoad(truck);
        road.addCarToRoad(car);

        assertEquals(5, road.getCountOfHumans());
    }
}
