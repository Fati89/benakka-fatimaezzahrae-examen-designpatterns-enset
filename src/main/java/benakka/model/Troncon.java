package benakka.model;

public class Troncon {
    private Site siteDepart;
    private Site siteArrivee;
    private double distance;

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
