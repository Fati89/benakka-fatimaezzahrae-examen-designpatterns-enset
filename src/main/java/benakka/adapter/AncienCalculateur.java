package benakka.adapter;

public class AncienCalculateur {

    public int prixCentimes(int poidsGrammes, double distanceKm) {
        return (int) (poidsGrammes * distanceKm * 0.5);
    }
}
