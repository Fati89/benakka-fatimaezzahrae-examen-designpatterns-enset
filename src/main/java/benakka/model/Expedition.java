package benakka.model;

import benakka.aspects.SecuredByAsppect;
import benakka.etat.EtatExpedition;
import benakka.etat.Preparation;
import benakka.observer.Observer;

import java.util.ArrayList;
import java.util.List;

public class Expedition {
    private Colis colis;
    private List<Troncon> itineraire;
    private EtatExpedition etat = new Preparation();
    private List<Observer> observateurs = new ArrayList<>();

    public Expedition(Colis colis) {
        this.colis = colis;
        this.itineraire = new ArrayList<>();
    }

    public void abonner(Observer o) {
        observateurs.add(o);
    }

    public void desabonner(Observer o) {
        observateurs.remove(o);
    }

    public void notifierObservateurs() {

        String nouvelEtat = etat.getClass().getSimpleName();

        for (Observer o : observateurs) {
            o.notifier(nouvelEtat);
        }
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

    @SecuredByAsppect(roles = {"AGENT"})
    public void expedier() {
        etat.expedier(this);
    }

    @SecuredByAsppect(roles = {"AGENT"})
    public void confirmerLivraison() {
        etat.confirmerLivraison(this);
    }

    public void setEtat(EtatExpedition etat) {
        this.etat = etat;
        notifierObservateurs();
    }

    public EtatExpedition getEtat() {
        return etat;
    }

    public List<Troncon> getItineraire() {
        return itineraire;
    }
}