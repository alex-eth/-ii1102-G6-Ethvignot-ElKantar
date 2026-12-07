# -ii1102-G6-Ethvignot-ElKantar
# Airline Reservation System — II.1102 (Groupe 6)

A Java 17 object-oriented airline management and reservation system built for the **II.1102 — Algorithmique et Programmation** project at ISEP.

## Team Members
* **Seraj El Kantar** — `Aeroport`, `Avion`, `Vol`, `Reservation`, `Main`
* **Alex Ethvignot** — `Personne`, `Employe`, `Pilote`, `PersonnelCabine`, `Passager`

---

## Project Architecture (`com.isep.airline`)

All classes reside under `src/main/java/com/isep/airline/`:

* **`Aeroport`**: Manages airport details (`nom`, `ville`, `description`), flight assignments (`affecterVol`), and airport CRUD operations.
* **`Avion`**: Manages aircraft fleet (`registration`, `model`, `capacity`), flight assignments (`assignFlight`), schedule availability checks (`checkAvailability`), and aircraft CRUD operations.
* **`Vol`**: Handles flight scheduling (`planFlight`, `modifyFlight`, `cancelFlight`), passenger manifests (`addPassenger`, `listingPassengers`), aircraft/crew assignments, and flight CRUD operations.
* **`Reservation`**: Links passengers to reserved flights with status tracking (`PENDING`, `CONFIRMED`, `CANCELLED`), confirmation/cancellation methods, and reservation CRUD operations.
* **`Personne`**: Base class for all people in the system (`id`, `name`, `address`, `contact`), with getters/setters and an info display method (`getInfo`).
* **`Employe`**: Extends `Personne`. Manages employee details and exposes the employee's role (`getRole`), inherited by `Pilote` and `PersonnelCabine`.
* **`Pilote`**: Extends `Employe`. Manages pilot details (`license`, `flightHours`), flight assignments (`assignFlight`, `getFlight`), role retrieval (`getRole`), and pilot CRUD operations.
* **`PersonnelCabine`**: Extends `Employe`. Manages cabin crew details (`qualification`), flight assignments (`assignFlight`, `getFlight`) linked to the cabin crew list of `Vol`, role retrieval (`getRole`), and cabin crew CRUD operations.
* **`Passager`**: Extends `Personne`. Manages passenger details (`passport`), flight booking (`bookFlight`), reservation cancellation (`cancelReservation`), reservation lookup (`getReservations`) through `Reservation`, and passenger CRUD operations.
* **`Main`**: Entry point demonstrating system workflows and CRUD operations across all modules.

---

## Prerequisites & How to Run

* **Java JDK:** Version 17 (configured in `pom.xml`)
* **Build Tool:** Apache Maven

### Option 1: Run in IntelliJ IDEA
1. Open the project folder in IntelliJ IDEA and let Maven load `pom.xml`.
2. Verify the Project SDK is set to **Java 17** (`File > Project Structure > Project`).
3. Open `src/main/java/com/isep/airline/Main.java` and click the green **Run (`▶`)** button.

### Option 2: Run via Terminal (Maven)
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.isep.airline.Main"
