package com.isep.airline;

import java.util.ArrayList;
import java.util.List;

public class Avion {
    private String registration;
    private String model;
    private int capacity;
    private List<Vol> assignedFlights;

    private static List<Avion> aircrafts = new ArrayList<Avion>();

    // Full constructor
    public Avion(String registration, String model, int capacity) {
        this.registration = registration;
        this.model = model;
        this.capacity = capacity;
        this.assignedFlights = new ArrayList<Vol>();
    }

    // 1-argument constructor (keeps Main.java compatible)
    public Avion(String registration) {
        this(registration, "Unknown", 0);
    }

    // --- UML Methods ---
    public boolean assignFlight(Vol flight) {
        if (flight == null || assignedFlights.contains(flight)) {
            return false;
        }
        assignedFlights.add(flight);
        flight.setAircraft(this);
        return true;
    }

    public boolean checkAvailability(String departureTime) {
        for (Vol v : assignedFlights) {
            if (v.getDepartureTime() != null && v.getDepartureTime().equalsIgnoreCase(departureTime)) {
                return false;
            }
        }
        return true;
    }

    // --- CRUD Methods ---
    public static boolean addAircraft(Avion avion) {
        if (avion == null || findAircraft(avion.getRegistration()) != null) {
            return false;
        }
        aircrafts.add(avion);
        return true;
    }

    public static Avion findAircraft(String registration) {
        for (Avion a : aircrafts) {
            if (a.getRegistration().equalsIgnoreCase(registration)) {
                return a;
            }
        }
        return null;
    }

    public static boolean updateAircraft(String registration, String newModel, int newCapacity) {
        Avion a = findAircraft(registration);
        if (a == null) return false;
        if (newModel != null) a.setModel(newModel);
        if (newCapacity > 0) a.setCapacity(newCapacity);
        return true;
    }

    public static boolean deleteAircraft(String registration) {
        for (int i = 0; i < aircrafts.size(); i++) {
            if (aircrafts.get(i).getRegistration().equalsIgnoreCase(registration)) {
                aircrafts.remove(i);
                return true;
            }
        }
        return false;
    }


    public String getRegistration() { return registration; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public List<Vol> getAssignedFlights() { return assignedFlights; }
}