package com.isep.airline;

import java.util.ArrayList;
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

    // Press Alt + Insert here -> Getter and Setter -> select nom, ville, description -> OK

    public List<String> getVolsAffectes() {
        return volsAffectes;
    }

    public void affecterVol(String numeroVol) {
        if (numeroVol != null && !volsAffectes.contains(numeroVol)) {
            volsAffectes.add(numeroVol);
        }
    }
}