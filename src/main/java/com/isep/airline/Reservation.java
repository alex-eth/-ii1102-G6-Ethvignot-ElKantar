package com.isep.airline;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Reservation {

    private String reservationNumber;
    private LocalDate reservationDate;
    private String status;
    private Passager passenger;
    private List<Vol> reservedFlights;


    private static List<Reservation> reservations = new ArrayList<Reservation>();

    public static List<Reservation> getAllReservations() {
        return reservations;
    }


    public Reservation(String reservationNumber, Passager passenger, List<Vol> reservedFlights) {
        this.reservationNumber = reservationNumber;
        this.reservationDate = LocalDate.now();
        this.status = "PENDING";
        this.passenger = passenger;
        this.reservedFlights = new ArrayList<Vol>(reservedFlights);
    }


    public void confirmReservation() {
        this.status = "CONFIRMED";
    }

    public void cancelReservation() {
        this.status = "CANCELLED";
    }

    public void modifyReservation(List<Vol> newFlights) {
        this.reservedFlights = new ArrayList<Vol>(newFlights);
    }



    // Create
    public static boolean addReservation(Reservation r) {
        if (r == null || findReservation(r.getReservationNumber()) != null) {
            return false;
        }
        reservations.add(r);
        return true;
    }

    // Read (for-each loop traversal)
    public static Reservation findReservation(String reservationNumber) {
        if (reservationNumber == null) {
            return null;
        }
        for (Reservation r : reservations) {
            if (r.getReservationNumber().equalsIgnoreCase(reservationNumber)) {
                return r;
            }
        }
        return null;
    }

    // Update
    public static boolean updateReservation(String reservationNumber, String newStatus, List<Vol> newFlights) {
        Reservation r = findReservation(reservationNumber);
        if (r == null) {
            return false;
        }
        if (newStatus != null) {
            r.setStatus(newStatus);
        }
        if (newFlights != null) {
            r.modifyReservation(newFlights);
        }
        return true;
    }


    public static boolean deleteReservation(String reservationNumber) {
        if (reservationNumber == null) {
            return false;
        }
        for (int i = 0; i < reservations.size(); i++) {
            if (reservations.get(i).getReservationNumber().equalsIgnoreCase(reservationNumber)) {
                reservations.remove(i);
                return true;
            }
        }
        return false;
    }


    public String getReservationNumber() { return reservationNumber; }
    public LocalDate getReservationDate() { return reservationDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Passager getPassenger() { return passenger; }
    public List<Vol> getReservedFlights() { return reservedFlights; }
}