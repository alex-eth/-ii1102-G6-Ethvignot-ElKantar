package com.isep.airline;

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

        // 3. Test Avion, Vol UML methods & CRUD
        Avion a1 = new Avion("F-GZNA");
        Vol v1 = new Vol("AF006", cdg, jfk, "2026-12-15 10:30", "2026-12-15 13:00");
        v1.setAircraft(a1);
        v1.addPassenger(p1);
        Vol.addFlight(v1);

        Vol foundFlight = Vol.findFlight("AF006");
        System.out.println("Flight: " + foundFlight.getFlightNumber()
                + " (" + foundFlight.getOrigin().getNom() + " -> " + foundFlight.getDestination().getNom() + ")"
                + " | Aircraft: " + foundFlight.getAircraft().getRegistration()
                + " | Passengers: " + foundFlight.listingPassengers().size()
                + " | Status: " + foundFlight.getStatus());

        Vol.updateFlight("AF006", null, null, "DELAYED");
        System.out.println("Updated flight status: " + Vol.findFlight("AF006").getStatus());
    }
}