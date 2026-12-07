package com.isep.airline;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        seedInitialData();

        int choice = -1;
        while (choice != 0) {
            System.out.println("\n=== AIRLINE RESERVATION SYSTEM (GROUPE 6) ===");
            System.out.println("1. Airports (Create / Search / Assign Flight)");
            System.out.println("2. Aircraft (Create / Search / Check Availability)");
            System.out.println("3. Crew (Add Pilot / Add Cabin Crew / View Info)");
            System.out.println("4. Flights (Create / Assign Crew & Aircraft / List Passengers / Cancel)");
            System.out.println("5. Passengers & Reservations (Register / Book Flight / View / Cancel)");
            System.out.println("0. Exit");
            System.out.print("Select an option: ");

            if (!scanner.hasNextInt()) {
                scanner.nextLine();
                System.out.println("Please enter a valid number.");
                continue;
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    handleAirports(scanner);
                    break;
                case 2:
                    handleAircraft(scanner);
                    break;
                case 3:
                    handleCrew(scanner);
                    break;
                case 4:
                    handleFlights(scanner);
                    break;
                case 5:
                    handleReservations(scanner);
                    break;
                case 0:
                    System.out.println("Exiting Airline Reservation System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }

    private static void seedInitialData() {
        Aeroport cdg = new Aeroport("CDG", "Paris", "Charles de Gaulle Airport");
        Aeroport jfk = new Aeroport("JFK", "New York", "John F. Kennedy International");
        Aeroport.addAirport(cdg);
        Aeroport.addAirport(jfk);

        Avion b777 = new Avion("F-GSQD", "Boeing 777-300ER", 300);
        Avion.addAircraft(b777);

        Pilote pilot = new Pilote("EMP-01", "Jean Dupont", "Paris", "0601020304",
                1001, LocalDate.of(2019, 4, 15), "ATPL-8842", 5200);
        Pilote.addPilot(pilot);

        PersonnalCabine cabin = new PersonnalCabine("EMP-02", "Claire Moreau", "Lyon", "0605060708",
                1002, LocalDate.of(2021, 9, 1), "Senior Purser");
        PersonnalCabine.addCabinMember(cabin);

        Vol af006 = new Vol("AF006", cdg, jfk, "2026-12-15 10:30", "2026-12-15 13:15");
        Vol.addFlight(af006);
        af006.setAircraft(b777);
        b777.assignFlight(af006);
        cdg.affecterVol("AF006");
        af006.assignPilot(pilot);
        af006.addCabinMember(cabin);

        Passager p1 = new Passager("PASS-01", "Alice Martin", "Paris", "alice@email.com", "FR998877");
        Passager.addPassenger(p1);
        p1.bookFlight(af006);
        af006.addPassenger(p1);
    }

    private static void handleAirports(Scanner sc) {
        System.out.println("\n--- AIRPORTS ---");
        System.out.println("1. Add Airport | 2. Search Airport | 3. Assign Flight to Airport");
        System.out.print("Choice: ");
        int sub = readInt(sc);

        if (sub == 1) {
            System.out.print("Airport code/name (e.g., LHR): ");
            String name = sc.nextLine();
            System.out.print("City: ");
            String city = sc.nextLine();
            System.out.print("Description: ");
            String desc = sc.nextLine();
            boolean added = Aeroport.addAirport(new Aeroport(name, city, desc));
            System.out.println(added ? "Airport added." : "Airport already exists.");
        } else if (sub == 2) {
            System.out.print("Airport name: ");
            Aeroport a = Aeroport.findAirport(sc.nextLine());
            if (a == null) {
                System.out.println("Airport not found.");
            } else {
                System.out.println(a.getNom() + " (" + a.getVille() + ") - " + a.getDescription()
                        + " | Flights: " + a.getVolsAffectes());
            }
        } else if (sub == 3) {
            System.out.print("Airport name: ");
            Aeroport a = Aeroport.findAirport(sc.nextLine());
            if (a == null) {
                System.out.println("Airport not found.");
                return;
            }
            System.out.print("Flight number: ");
            a.affecterVol(sc.nextLine());
            System.out.println("Flight assigned to " + a.getNom());
        }
    }

    private static void handleAircraft(Scanner sc) {
        System.out.println("\n--- AIRCRAFT ---");
        System.out.println("1. Add Aircraft | 2. Search Aircraft | 3. Check Availability");
        System.out.print("Choice: ");
        int sub = readInt(sc);

        if (sub == 1) {
            System.out.print("Registration (e.g., F-GKXA): ");
            String reg = sc.nextLine();
            System.out.print("Model: ");
            String model = sc.nextLine();
            System.out.print("Capacity: ");
            int cap = readInt(sc);
            boolean added = Avion.addAircraft(new Avion(reg, model, cap));
            System.out.println(added ? "Aircraft added." : "Aircraft already exists.");
        } else if (sub == 2) {
            System.out.print("Registration: ");
            Avion av = Avion.findAircraft(sc.nextLine());
            if (av == null) {
                System.out.println("Aircraft not found.");
            } else {
                System.out.println(av.getRegistration() + " | Model: " + av.getModel()
                        + " | Capacity: " + av.getCapacity());
            }
        } else if (sub == 3) {
            System.out.print("Registration: ");
            Avion av = Avion.findAircraft(sc.nextLine());
            if (av == null) {
                System.out.println("Aircraft not found.");
                return;
            }
            System.out.print("Date/time to check (e.g., 2026-12-15 10:30): ");
            String dateTime = sc.nextLine();
            System.out.println("Available: " + av.checkAvailability(dateTime));
        }
    }

    private static void handleCrew(Scanner sc) {
        System.out.println("\n--- CREW ---");
        System.out.println("1. Add Pilot | 2. Add Cabin Crew | 3. Search Crew Member");
        System.out.print("Choice: ");
        int sub = readInt(sc);

        if (sub == 1) {
            System.out.print("ID (e.g., EMP-03): ");
            String id = sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Address: ");
            String addr = sc.nextLine();
            System.out.print("Contact: ");
            String contact = sc.nextLine();
            System.out.print("Employee Number: ");
            int empNum = readInt(sc);
            System.out.print("License: ");
            String license = sc.nextLine();
            System.out.print("Flight hours: ");
            int hours = readInt(sc);
            Pilote.addPilot(new Pilote(id, name, addr, contact, empNum, LocalDate.now(), license, hours));
        } else if (sub == 2) {
            System.out.print("ID (e.g., EMP-04): ");
            String id = sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Address: ");
            String addr = sc.nextLine();
            System.out.print("Contact: ");
            String contact = sc.nextLine();
            System.out.print("Employee Number: ");
            int empNum = readInt(sc);
            System.out.print("Qualification: ");
            String qual = sc.nextLine();
            PersonnalCabine.addCabinMember(new PersonnalCabine(id, name, addr, contact, empNum, LocalDate.now(), qual));
        } else if (sub == 3) {
            System.out.print("Crew ID: ");
            String id = sc.nextLine();
            Pilote p = Pilote.searchPilot(id);
            if (p != null) {
                p.getInfos();
                return;
            }
            PersonnalCabine pc = PersonnalCabine.searchCabinMember(id);
            if (pc != null) {
                pc.getInfo();
                return;
            }
            System.out.println("Crew member not found.");
        }
    }

    private static void handleFlights(Scanner sc) {
        System.out.println("\n--- FLIGHTS ---");
        System.out.println("1. Create Flight | 2. Flight Details & Passengers | 3. Assign Pilot | 4. Assign Cabin Crew | 5. Cancel Flight");
        System.out.print("Choice: ");
        int sub = readInt(sc);

        if (sub == 1) {
            System.out.print("Flight Number (e.g., AF102): ");
            String num = sc.nextLine();
            System.out.print("Origin Airport code: ");
            Aeroport orig = Aeroport.findAirport(sc.nextLine());
            System.out.print("Destination Airport code: ");
            Aeroport dest = Aeroport.findAirport(sc.nextLine());
            System.out.print("Departure Time: ");
            String dep = sc.nextLine();
            System.out.print("Arrival Time: ");
            String arr = sc.nextLine();
            boolean added = Vol.addFlight(new Vol(num, orig, dest, dep, arr));
            System.out.println(added ? "Flight created." : "Flight number already exists.");
        } else if (sub == 2) {
            System.out.print("Flight Number: ");
            Vol v = Vol.findFlight(sc.nextLine());
            if (v == null) {
                System.out.println("Flight not found.");
                return;
            }
            System.out.println("Flight " + v.getFlightNumber() + " | Status: " + v.getStatus()
                    + " | Departure: " + v.getDepartureTime() + " | Arrival: " + v.getArrivalTime());
            System.out.println("Pilots assigned: " + v.getPilots().size()
                    + " | Cabin crew: " + v.getCabinCrew().size()
                    + " | Passengers: " + v.listingPassengers().size());
            for (Passager p : v.listingPassengers()) {
                System.out.println(" - " + p.getName() + " (" + p.getPassport() + ")");
            }
        } else if (sub == 3) {
            System.out.print("Flight Number: ");
            Vol v = Vol.findFlight(sc.nextLine());
            System.out.print("Pilot ID: ");
            Pilote p = Pilote.searchPilot(sc.nextLine());
            if (v != null && p != null) {
                v.assignPilot(p);
            } else {
                System.out.println("Flight or Pilot not found.");
            }
        } else if (sub == 4) {
            System.out.print("Flight Number: ");
            Vol v = Vol.findFlight(sc.nextLine());
            System.out.print("Cabin Crew ID: ");
            PersonnalCabine pc = PersonnalCabine.searchCabinMember(sc.nextLine());
            if (v != null && pc != null) {
                v.addCabinMember(pc);
            } else {
                System.out.println("Flight or Cabin Crew not found.");
            }
        } else if (sub == 5) {
            System.out.print("Flight Number: ");
            Vol v = Vol.findFlight(sc.nextLine());
            if (v != null) {
                v.cancelFlight();
                System.out.println("Flight " + v.getFlightNumber() + " cancelled.");
            } else {
                System.out.println("Flight not found.");
            }
        }
    }

    private static void handleReservations(Scanner sc) {
        System.out.println("\n--- PASSENGERS & RESERVATIONS ---");
        System.out.println("1. Register Passenger | 2. Book Flight | 3. View Reservation | 4. Cancel Reservation");
        System.out.print("Choice: ");
        int sub = readInt(sc);

        if (sub == 1) {
            System.out.print("Passenger ID (e.g., PASS-02): ");
            String id = sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Address: ");
            String addr = sc.nextLine();
            System.out.print("Contact: ");
            String contact = sc.nextLine();
            System.out.print("Passport: ");
            String passport = sc.nextLine();
            Passager.addPassenger(new Passager(new String(id), name, addr, contact, passport));
        } else if (sub == 2) {
            System.out.print("Passenger ID: ");
            Passager p = Passager.searchPassenger(sc.nextLine());
            System.out.print("Flight Number: ");
            Vol v = Vol.findFlight(sc.nextLine());
            if (p == null || v == null) {
                System.out.println("Passenger or Flight not found.");
                return;
            }
            p.bookFlight(v);
            v.addPassenger(p);
        } else if (sub == 3) {
            System.out.print("Reservation Number (e.g., RES-FR998877-1): ");
            Reservation r = Reservation.findReservation(sc.nextLine());
            if (r == null) {
                System.out.println("Reservation not found.");
            } else {
                System.out.println("Reservation " + r.getReservationNumber()
                        + " | Passenger: " + r.getPassenger().getName()
                        + " | Date: " + r.getReservationDate()
                        + " | Status: " + r.getStatus());
            }
        } else if (sub == 4) {
            System.out.print("Reservation Number: ");
            String resNum = sc.nextLine();
            Reservation r = Reservation.findReservation(resNum);
            if (r == null) {
                System.out.println("Reservation not found.");
            } else {
                r.cancelReservation();
                System.out.println("Reservation " + resNum + " cancelled.");
            }
        }
    }

    private static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            sc.nextLine();
            System.out.print("Enter a valid number: ");
        }
        int val = sc.nextInt();
        sc.nextLine();
        return val;
    }
}