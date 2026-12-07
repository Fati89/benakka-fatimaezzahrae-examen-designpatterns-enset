package benakka.etat;

import benakka.model.Expedition;
import benakka.model.Troncon;

public interface EtatExpedition {
    void ajouterTroncon(Expedition e, Troncon t);
    void expedier(Expedition e);
    void confirmerLivraison(Expedition e);
}
