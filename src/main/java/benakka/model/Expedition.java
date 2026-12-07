package benakka.model;

import java.util.ArrayList;
import java.util.List;

public class Expedition {
    private Colis colis;
    private List<Troncon> itineraire;

    public Expedition(Colis colis) {
        this.colis = colis;
        this.itineraire = new ArrayList<>();
    }

    public void ajouterTroncon(Troncon troncon) {
        if (!itineraire.isEmpty()) {
            Troncon dernier = itineraire.get(itineraire.size() - 1);

            if (!dernier.getSiteArrivee().getCode().equals(troncon.getSiteDepart().getCode())) {
                throw new IllegalArgumentException("Les tronçons ne sont pas continus");
            }
        }
        itineraire.add(troncon);
    }

    public double estimerCout(){
        double cout=0;
        for(Troncon t:itineraire){
            cout += t.getTarificationStrategy().calculeTarif(colis.getPoids(), t.getDistance());
        }
        return cout;
    }

    public Colis getColis() {
        return colis;
    }

    public List<Troncon> getItineraire() {
        return itineraire;
    }
}