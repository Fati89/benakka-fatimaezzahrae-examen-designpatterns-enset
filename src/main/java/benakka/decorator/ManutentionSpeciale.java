package benakka.decorator;

public class ManutentionSpeciale extends OptionDecorator {
    @Override
    public double ajouterCout(double cout) {
        return cout+7;
    }

    @Override
    public double calculeTarif(double p, double d) {
        return 0;
    }
}
