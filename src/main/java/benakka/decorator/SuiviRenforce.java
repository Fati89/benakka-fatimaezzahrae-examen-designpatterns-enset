package benakka.decorator;

import benakka.strategy.TarificationStrategy;

public class SuiviRenforce extends OptionDecorator {

    public SuiviRenforce(TarificationStrategy strategie) {
        super(strategie);
    }

    @Override
    public double calculeTarif(double p, double d) {
        return strategie.calculeTarif(p, d) + 3;
    }
}
