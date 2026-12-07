package benakka.etat;

import benakka.model.Expedition;
import benakka.model.Troncon;

public class Preparation implements EtatExpedition {

    @Override
    public void ajouterTroncon(Expedition e, Troncon t) {
        e.ajouterTroncon(t);
    }

    @Override
    public void expedier(Expedition e) {

        if (e.getItineraire().isEmpty()) {
            throw new IllegalStateException("Itinéraire vide !");
        }

        e.setEtat(new EnTransit());
    }

    @Override
    public void confirmerLivraison(Expedition e) {
        throw new IllegalStateException(
                "Impossible de livrer une expédition en préparation"
        );
    }
}
