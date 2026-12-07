package com.isep.airline;
import java.time.LocalDate;


public abstract class Employe extends Personne {
    protected int numeroEmploye;
    protected LocalDate dateEmbauche;

    public Employe(int identifiant, String nom, String adresse, String contact,
                   int numeroEmploye, LocalDate dateEmbauche) {
        super(identifiant, nom, adresse, contact);
        this.numeroEmploye = numeroEmploye;
        this.dateEmbauche = dateEmbauche;
    }


    public abstract String obtenirRole();

    public void obtenirInfos() {
        super.obtenirInfos();
        System.out.println("N° employee: " + numeroEmploye);
        System.out.println("Date d'embauche : " + dateEmbauche);
        System.out.println("Role : " + obtenirRole());
    }

}