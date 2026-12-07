package benakka.etat;

import benakka.model.Expedition;
import benakka.model.Troncon;

public class Livree implements EtatExpedition {

    @Override
    public void ajouterTroncon(Expedition e, Troncon t) {
        throw new IllegalStateException(
                "Impossible de modifier une expédition livrée"
        );
    }

    @Override
    public void expedier(Expedition e) {
        throw new IllegalStateException(
                "L'expédition est déjà livrée"
        );
    }

    @Override
    public void confirmerLivraison(Expedition e) {
        throw new IllegalStateException(
                "L'expédition est déjà livrée"
        );
    }
}