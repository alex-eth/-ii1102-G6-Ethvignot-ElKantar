import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Avion {

    private String immatriculation;
    private String modele;
    private int capacite;

    private List<Vol> vols = new ArrayList<>();

    public Avion(String immatriculation, String modele, int capacite) {
        this.immatriculation = immatriculation;
        this.modele = modele;
        this.capacite = capacite;
    }

    public void affecterVol(Vol vol) {
        if (vol == null) {
            throw new IllegalArgumentException("Le vol ne peut pas être null");
        }
        if (!verifierDisponibilite(vol.getDateHeureDepart(), vol.getDateHeureArrivee(), vol)) {
            throw new IllegalStateException(
                    "L'avion " + immatriculation + " n'est pas disponible sur ce créneau");
        }
        if (!vols.contains(vol)) {
            vols.add(vol);
        }
        if (vol.getAvion() != this) {
            vol.setAvion(this);
        }
    }

    public void retirerVol(Vol vol) {
        vols.remove(vol);
    }

    public boolean verifierDisponibilite(LocalDateTime debut, LocalDateTime fin) {
        return verifierDisponibilite(debut, fin, null);
    }

    public boolean verifierDisponibilite(LocalDateTime debut, LocalDateTime fin, Vol aIgnorer) {
        if (debut == null || fin == null || !fin.isAfter(debut)) {
            throw new IllegalArgumentException("Créneau invalide");
        }
        for (Vol v : vols) {
            if (v == aIgnorer || Vol.ANNULE.equals(v.getEtat())) {
                continue;
            }
            boolean chevauchement = debut.isBefore(v.getDateHeureArrivee())
                    && fin.isAfter(v.getDateHeureDepart());
            if (chevauchement) {
                return false;
            }
        }
        return true;
    }

    public String getImmatriculation() { return immatriculation; }
    public void setImmatriculation(String immatriculation) { this.immatriculation = immatriculation; }

    public String getModele() { return modele; }
    public void setModele(String modele) { this.modele = modele; }

    public int getCapacite() { return capacite; }
    public void setCapacite(int capacite) { this.capacite = capacite; }

    public List<Vol> getVols() { return vols; }

    @Override
    public String toString() {
        return immatriculation + " - " + modele;
    }
}
