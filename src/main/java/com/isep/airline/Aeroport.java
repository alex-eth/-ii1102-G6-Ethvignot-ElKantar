package com.isep.airline;



import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
//HELO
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
}
