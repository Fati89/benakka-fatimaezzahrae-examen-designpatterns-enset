package benakka.model;

import benakka.aspects.SecuredByAsppect;

public class Colis {
    private String reference;
    private double poids;

    public Colis(String reference, double poids) {
        if (poids <= 0) {
            throw new IllegalArgumentException("Le poids doit être positif");
        }
        this.reference = reference;
        this.poids = poids;
    }

    // Getters et Setters
    public String getReference() {
        return reference;
    }

    public double getPoids() {
        return poids;
    }


}
