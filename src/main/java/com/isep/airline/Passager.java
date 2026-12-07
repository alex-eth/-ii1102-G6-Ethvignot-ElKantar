package com.isep.airline;
import java.util.ArrayList;
import java.util.List;

public class Passager extends Personne {

    private String passport;
    private static List<Passager> passengerList = new ArrayList<>();
    private static int reservationCounter = 1;
    public Passager(String id, String name, String address, String contact, String passport) {
        super(id, name, address, contact);
        this.passport = passport;

    }

    public Passager(String passport) {
        super(passport, "Unknown", "Unknown", "Unknown");
        this.passport = passport;
    }


    public Reservation bookFlight(List<Vol> flights) {

        if (flights == null || flights.isEmpty()) {
            System.out.println("No flight selected.");
            return null;

        }
        String number = "RES-" + passport + "-" + reservationCounter++;
        Reservation r = new Reservation(number, this, flights);

        if (!Reservation.addReservation(r)) {

            System.out.println("Reservation could not be created.");
            return null;
        }

        r.confirmReservation();
        System.out.println("Reservation " + number + " confirmed for " + name
                + " (" + flights.size() + " flight(s)).");
        return r;

    }


    public Reservation bookFlight(Vol flight) {
        List<Vol> flights = new ArrayList<>();
        flights.add(flight);
        return bookFlight(flights);

    }


    public boolean cancelReservation(String reservationNumber) {

        Reservation r = Reservation.findReservation(reservationNumber);
        if (r == null || r.getPassenger() != this) {
            System.out.println("Reservation not found for this passenger.");
            return false;
        }
        r.cancelReservation();
        System.out.println("Reservation " + reservationNumber + " cancelled.");
        return true;
    }


    public List<Reservation> getReservations() {

        List<Reservation> result = new ArrayList<>();
        for (Reservation r : Reservation.getAllReservations()) {
            if (r.getPassenger() == this) {
                result.add(r);
            }
        }
        return result;
    }
    public void getReservationInfo(String reservationNumber) {
        Reservation r = Reservation.findReservation(reservationNumber);
        if (r == null) {
            System.out.println("Reservation not found.");
            return;
        }

        System.out.println("Reservation: " + r.getReservationNumber());
        System.out.println("Date: " + r.getReservationDate());
        System.out.println("Status: " + r.getStatus());
        System.out.println("Number of flights: " + r.getReservedFlights().size());

    }


    public void getInfo() {
        super.getInfos();
        System.out.println("Passport: " + passport);
    }


    public static void addPassenger(Passager p) {
        if (searchPassenger(p.getId()) != null) {
            System.out.println("A passenger with this ID already exists.");
            return;
        }
        passengerList.add(p);
        System.out.println("Passenger " + p.getName() + " added.");
    }


    public static Passager searchPassenger(String id) {

        for (Passager p : passengerList) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    public static List<Passager> listPassengers() {
        return passengerList;
    }

    public static boolean updatePassenger(String id, String name, String address,
                                          String contact, String passport) {
        Passager p = searchPassenger(id);

        if (p == null) {
            System.out.println("Passenger not found.");
            return false;
        }

        p.setName(name);
        p.setAddress(address);
        p.setContact(contact);
        p.setPassport(passport);
        System.out.println("Passenger " + id + " updated.");
        return true;
    }

    public static boolean deletePassenger(String id) {
        Passager p = searchPassenger(id);
        if (p == null) {
            System.out.println("Passenger not found.");
            return false;
        }
        passengerList.remove(p);
        System.out.println("Passenger " + id + " deleted.");
        return true;

    }

    public String getPassport() { return passport; }
    public void setPassport(String passport) { this.passport = passport; }

}



