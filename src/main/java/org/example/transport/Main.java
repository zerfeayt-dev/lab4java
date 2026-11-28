package org.example.transport;

public class Main {
    public static void main(String[] args) {
        Bus<Passenger> bus = new Bus<>(3);
        bus.board(new Passenger("Іван"));
        bus.board(new Firefighter("Петро"));

        Taxi<Policeman> taxi = new Taxi<>(2);
        taxi.board(new Policeman("Олег"));

        FireTruck truck = new FireTruck(4);
        truck.board(new Firefighter("Андрій"));

        PoliceCar car = new PoliceCar(2);

        Road road = new Road();
        road.addCarToRoad(bus);
        road.addCarToRoad(taxi);
        road.addCarToRoad(truck);
        road.addCarToRoad(car);

        System.out.println("Людей на дорозі: " + road.getCountOfHumans()); // 4
    }
}
