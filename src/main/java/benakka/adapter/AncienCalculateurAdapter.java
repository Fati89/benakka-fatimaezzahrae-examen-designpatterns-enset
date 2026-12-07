package benakka.adapter;

import benakka.strategy.TarificationStrategy;

public class AncienCalculateurAdapter implements TarificationStrategy {

    private AncienCalculateur ancienCalculateur;

    public AncienCalculateurAdapter(AncienCalculateur ancienCalculateur) {
        this.ancienCalculateur = ancienCalculateur;
    }

    @Override
    public double calculeTarif(double p, double d) {
        int poidsGrammes = (int) Math.round(p * 1000);
        int prixCentimes = ancienCalculateur.prixCentimes(poidsGrammes, d);
        return prixCentimes / 100.0;
    }
}