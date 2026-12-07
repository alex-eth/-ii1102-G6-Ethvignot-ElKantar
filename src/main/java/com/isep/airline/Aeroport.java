package com.isep.airline;



import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Aeroport {
    private String nom;
    private String ville;
    private String description;
    private List<String> volsAffectes;

    public Aeroport(String nom, String ville, String description) {
        this.nom = nom;
        this.ville = ville;
        this.description = description;
        this.volsAffectes = new ArrayList<>();
    }

    public String getNom() {
        return nom;
    }

    public String getVille() {
        return ville;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getVolsAffectes() {
        return Collections.unmodifiableList(volsAffectes);
    }

    public void affecterVol(String numeroVol) {
        if (numeroVol != null && !volsAffectes.contains(numeroVol)) {
            volsAffectes.add(numeroVol);

        }
    }
    private static final List<Aeroport> airports = new ArrayList<>();

    public void setVille(String ville) { this.ville = ville; }
    public void setDescription(String description) { this.description = description; }

    // Create
    public static boolean addAirport(Aeroport airport) {
        if (airport == null || findAirport(airport.getNom()) != null) return false;
        return airports.add(airport);
    }

    // Read
    public static Aeroport findAirport(String name) {
        return airports.stream()
                .filter(a -> a.getNom().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    // Update
    public static boolean updateAirport(String name, String newCity, String newDescription) {
        Aeroport a = findAirport(name);
        if (a == null) return false;
        if (newCity != null) a.setVille(newCity);
        if (newDescription != null) a.setDescription(newDescription);
        return true;
    }

    // Delete
    public static boolean deleteAirport(String name) {
        return airports.removeIf(a -> a.getNom().equalsIgnoreCase(name));
    }
}

