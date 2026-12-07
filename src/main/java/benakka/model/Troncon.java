package benakka.model;

import benakka.strategy.TarifStandard;
import benakka.strategy.TarificationStrategy;

public class Troncon {
    private Site siteDepart;
    private Site siteArrivee;
    private double distance;
    private TarificationStrategy tarificationStrategy = new TarifStandard();

    public void setTarificationStrategy(TarificationStrategy tarificationStrategy) {
        this.tarificationStrategy = tarificationStrategy;
    }

    public TarificationStrategy getTarificationStrategy() {
        return this.tarificationStrategy;
    }


    public Troncon(Site siteDepart, Site siteArrivee, double distance) {
        if (distance <= 0) {
            throw new IllegalArgumentException("La distance doit être positive");
        }
        this.siteDepart = siteDepart;
        this.siteArrivee = siteArrivee;
        this.distance = distance;
    }

    // Getters
    public Site getSiteDepart() {
        return siteDepart;
    }

    public Site getSiteArrivee() {
        return siteArrivee;
    }

    public double getDistance() {
        return distance;
    }


}
