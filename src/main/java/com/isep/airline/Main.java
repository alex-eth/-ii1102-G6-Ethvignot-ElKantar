package com.isep.airline;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Airline Reservation System ===");

        // 1. Test Aeroport & CRUD
        Aeroport cdg = new Aeroport("CDG", "Paris", "Charles de Gaulle");
        Aeroport jfk = new Aeroport("JFK", "New York", "John F. Kennedy");
        Aeroport.addAirport(cdg);
        Aeroport.addAirport(jfk);

        cdg.affecterVol("AF006");
        System.out.println("Found airport: " + Aeroport.findAirport("CDG").getVille()
                + " | Flights: " + cdg.getVolsAffectes());

        // 2. Test Reservation, UML methods & CRUD
        Passager p1 = new Passager("P123456");
        List<Vol> flights = new ArrayList<Vol>();
        flights.add(new Vol("AF006"));
        flights.add(new Vol("AF007"));

        Reservation r1 = new Reservation("RES001", p1, flights);
        Reservation.addReservation(r1);
        System.out.println("Initial status: " + r1.getStatus());

        r1.confirmReservation();
        System.out.println("Updated status: " + Reservation.findReservation("RES001").getStatus()
                + " | Flights count: " + r1.getReservedFlights().size());

        // 3. Test Avion & Vol UML methods + CRUD
        Avion a1 = new Avion("F-GZNA", "Boeing 777-300ER", 381);
        Avion.addAircraft(a1);

        Vol v1 = new Vol("AF006", cdg, jfk, "2026-12-15 10:30", "2026-12-15 13:00");
        a1.assignFlight(v1);
        v1.addPassenger(p1);
        Pilote pilot1 = new Pilote(1, "Jean Dupont", "Paris", "0600000000", 101, LocalDate.of(2020, 5, 10), "ATPL-99", 4500);
        Pilote.addPilot(pilot1);
        v1.assignPilot(pilot1);
        Vol.addFlight(v1);

        Vol foundFlight = Vol.findFlight("AF006");
        System.out.println("Flight: " + foundFlight.getFlightNumber()
                + " (" + foundFlight.getOrigin().getNom() + " -> " + foundFlight.getDestination().getNom() + ")"
                + " | Aircraft: " + foundFlight.getAircraft().getRegistration()
                + " (" + Avion.findAircraft("F-GZNA").getModel() + ")"
                + " | Passengers: " + foundFlight.listingPassengers().size());

        System.out.println("Available at 2026-12-15 10:30? " + a1.checkAvailability("2026-12-15 10:30"));
        System.out.println("Available at 2026-12-16 10:30? " + a1.checkAvailability("2026-12-16 10:30"));
    }
}