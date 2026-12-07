package benakka.decorator;

import benakka.strategy.TarificationStrategy;

public class ManutentionSpeciale extends OptionDecorator {
    public ManutentionSpeciale(TarificationStrategy strategie) {
        super(strategie);
    }
    @Override
    public double calculeTarif(double p, double d) {
        return strategie.calculeTarif(p, d) + 7;
    }
}
