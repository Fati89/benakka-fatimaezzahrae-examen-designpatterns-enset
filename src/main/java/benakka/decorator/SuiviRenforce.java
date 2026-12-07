package benakka.decorator;

public class SuiviRenforce extends OptionDecorator {
    @Override
    public double ajouterCout(double cout) {
        return cout+3;
    }

    @Override
    public double calculeTarif(double p, double d) {
        return 0;
    }
}
