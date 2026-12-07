package benakka.etat;

import benakka.model.Expedition;
import benakka.model.Troncon;

public class EnTransit implements EtatExpedition {

    @Override
    public void ajouterTroncon(Expedition e, Troncon t) {
        throw new IllegalStateException(
                "Modification interdite : expédition en transit"
        );
    }

    @Override
    public void expedier(Expedition e) {
        throw new IllegalStateException(
                "L'expédition est déjà en transit"
        );
    }

    @Override
    public void confirmerLivraison(Expedition e) {
        e.setEtat(new Livree());
    }
}