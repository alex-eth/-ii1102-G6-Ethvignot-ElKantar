package com.isep.airline;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PersonnalCabine extends Employe {

    private String qualification;
    private Vol flight;
    private static List<PersonnalCabine> cabinCrewList = new ArrayList<PersonnalCabine>();

    public PersonnalCabine(String id, String name, String address, String contact,
                           int employeeNumber, LocalDate hireDate, String qualification) {
        super(id, name, address, contact, employeeNumber, hireDate);
        this.qualification = qualification;
    }

    public boolean assignFlight(Vol flight) {

        if (flight == null) {
            System.out.println("Flight not found.");
            return false;
        }

        this.flight = flight;
        flight.addCabinMember(this);
        System.out.println(getName() + " assigned to flight " + flight.getFlightNumber());

        return true;
    }


    public boolean assignFlight(String flightNumber) {
        return assignFlight(Vol.findFlight(flightNumber));
    }


    public Vol getFlight() {
        return flight;

    }


    public String getRole() {
        return "Cabin crew";
    }

    public void getInfo() {

        super.getInfos();
        System.out.println("Role: " + getRole());
        System.out.println("Qualification: " + qualification);
        if (flight != null) {
            System.out.println("Assigned flight: " + flight.getFlightNumber());

        } else {
            System.out.println("Assigned flight: none");

        }
    }



    public static boolean addCabinMember(PersonnalCabine p) {
        if (p == null || searchCabinMember(p.getId()) != null) {
            System.out.println("Cabin crew member already exists or is invalid.");
            return false;

        }
        cabinCrewList.add(p);
        System.out.println("Cabin crew member " + p.getName() + " added.");
        return true;

    }


    public static PersonnalCabine searchCabinMember(String id) {

        if (id == null) {
            return null;
        }

        for (PersonnalCabine p : cabinCrewList) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    public static List<PersonnalCabine> listCabinMembers() {
        return cabinCrewList;
    }


    public static boolean updateCabinMember(String id, String name, String address,
                                            String contact, String qualification) {
        PersonnalCabine p = searchCabinMember(id);
        if (p == null) {
            System.out.println("Cabin crew member not found.");
            return false;
        }

        p.setName(name);
        p.setAddress(address);
        p.setContact(contact);
        p.setQualification(qualification);
        System.out.println("Cabin crew member " + id + " updated.");
        return true;

    }



    public static boolean deleteCabinMember(String id) {
        PersonnalCabine p = searchCabinMember(id);
        if (p == null) {
            System.out.println("Cabin crew member not found.");
            return false;
        }
        cabinCrewList.remove(p);
        System.out.println("Cabin crew member " + id + " deleted.");
        return true;
    }

    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }


}


