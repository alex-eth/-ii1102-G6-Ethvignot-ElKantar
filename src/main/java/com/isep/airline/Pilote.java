package com.isep.airline;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class Pilote extends Employe {

    private String license;
    private int flightHours;
    private String flightNumber; // assigned flight (to be replaced by a Vol object later)


    private static List<Pilote> pilotList = new ArrayList<>();
    public Pilote(String id, String name, String address, String contact,
                  int employeeNumber, LocalDate hireDate,
                  String license, int flightHours) {
        super(id, name, address, contact, employeeNumber, hireDate);
        this.license = license;
        this.flightHours = flightHours;
    }

    public void affectFlight(String flightNumber) {
        this.flightNumber = flightNumber;
        System.out.println("Pilot " + name + " assigned to flight " + flightNumber);
    }


    public String getFlight() {
        return flightNumber;
    }



    public String getRole() {
        return "Pilot";

    }

    public void getInfos() {

        super.getInfos();
        System.out.println("License: " + license);
        System.out.println("Flight hours: " + flightHours);
        System.out.println("Assigned flight: " + (flightNumber != null ? flightNumber : "none"));
    }


    public static void addPilot(Pilote p) {
        if (searchPilot(p.getId()) != null) {
            System.out.println("A pilot with this ID already exists.");
            return;
        }
        pilotList.add(p);
        System.out.println("Pilot " + p.getName() + " added.");
    }


    public static Pilote searchPilot(String id) {
        for (Pilote p : pilotList) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    public static List<Pilote> listPilots() {
        return pilotList;
    }



    public static boolean updatePilot(String id, String name, String address,
                                      String contact, String license, int flightHours) {
        Pilote p = searchPilot(id);
        if (p == null) {
            System.out.println("Pilot not found.");
            return false;
        }

        p.setName(name);
        p.setAddress(address);
        p.setContact(contact);
        p.setLicense(license);
        p.setFlightHours(flightHours);
        System.out.println("Pilot " + id + " updated.");
        return true;

    }


    public static boolean deletePilot(String id) {
        Pilote p = searchPilot(id);
        if (p == null) {
            System.out.println("Pilot not found.");
            return false;
        }
        pilotList.remove(p);
        System.out.println("Pilot " + id + " deleted.");
        return true;
    }



    public String getLicense() { return license; }
    public void setLicense(String license) { this.license = license; }
    public int getFlightHours() { return flightHours; }
    public void setFlightHours(int flightHours) { this.flightHours = flightHours; }

}



