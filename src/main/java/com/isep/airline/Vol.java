package com.isep.airline;

import java.util.ArrayList;
import java.util.List;

public class Vol {
    private String flightNumber;
    private Aeroport origin;
    private Aeroport destination;
    private String departureTime;
    private String arrivalTime;
    private String status;
    private Avion aircraft;
    private List<Passager> passengers;
    private List<Pilote> pilots;
    private List<PersonnalCabine> cabinCrew;

    private static List<Vol> flights = new ArrayList<Vol>();

    // Full constructor
    public Vol(String flightNumber, Aeroport origin, Aeroport destination,
               String departureTime, String arrivalTime) {
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.status = "SCHEDULED";
        this.passengers = new ArrayList<Passager>();
        this.pilots = new ArrayList<Pilote>();
        this.cabinCrew = new ArrayList<PersonnalCabine>();
    }

    // 1-argument constructor
    public Vol(String flightNumber) {
        this.flightNumber = flightNumber;
        this.status = "SCHEDULED";
        this.passengers = new ArrayList<Passager>();
        this.pilots = new ArrayList<Pilote>();
        this.cabinCrew = new ArrayList<PersonnalCabine>();
    }

    // --- UML Methods ---
    public void planFlight(String departureTime, String arrivalTime) {
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.status = "SCHEDULED";
    }

    public void cancelFlight() {
        this.status = "CANCELLED";
    }

    public void modifyFlight(String newDeparture, String newArrival, String newStatus) {
        if (newDeparture != null) this.departureTime = newDeparture;
        if (newArrival != null) this.arrivalTime = newArrival;
        if (newStatus != null) this.status = newStatus;
    }

    public void addPassenger(Passager p) {
        if (p != null && !passengers.contains(p)) {
            passengers.add(p);
        }
    }

    public List<Passager> listingPassengers() {
        return passengers;
    }

    public void assignPilot(Pilote p) {
        if (p != null && !pilots.contains(p)) {
            pilots.add(p);
            p.affectFlight(this.flightNumber);
        }
    }

    public List<Pilote> getPilots() {
        return pilots;
    }

    public void addCabinMember(PersonnalCabine member) {
        if (member != null && !cabinCrew.contains(member)) {
            cabinCrew.add(member);
            if (member.getFlight() != this) {
                member.assignFlight(this);
            }
        }
    }

    public List<PersonnalCabine> getCabinCrew() {
        return cabinCrew;
    }

    // --- CRUD Methods ---
    // Create
    public static boolean addFlight(Vol flight) {
        if (flight == null || findFlight(flight.getFlightNumber()) != null) {
            return false;
        }
        flights.add(flight);
        return true;
    }

    // Read
    public static Vol findFlight(String flightNumber) {
        if (flightNumber == null) return null;
        for (Vol v : flights) {
            if (v.getFlightNumber().equalsIgnoreCase(flightNumber)) {
                return v;
            }
        }
        return null;
    }

    // Update
    public static boolean updateFlight(String flightNumber, String newDeparture,
                                       String newArrival, String newStatus) {
        Vol v = findFlight(flightNumber);
        if (v == null) return false;
        v.modifyFlight(newDeparture, newArrival, newStatus);
        return true;
    }

    // Delete
    public static boolean deleteFlight(String flightNumber) {
        if (flightNumber == null) return false;
        for (int i = 0; i < flights.size(); i++) {
            if (flights.get(i).getFlightNumber().equalsIgnoreCase(flightNumber)) {
                flights.remove(i);
                return true;
            }
        }
        return false;
    }

 
    public String getFlightNumber() { return flightNumber; }
    public Aeroport getOrigin() { return origin; }
    public void setOrigin(Aeroport origin) { this.origin = origin; }
    public Aeroport getDestination() { return destination; }
    public void setDestination(Aeroport destination) { this.destination = destination; }
    public String getDepartureTime() { return departureTime; }
    public String getArrivalTime() { return arrivalTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Avion getAircraft() { return aircraft; }
    public void setAircraft(Avion aircraft) { this.aircraft = aircraft; }
}
