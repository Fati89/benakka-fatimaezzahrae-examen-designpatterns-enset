package benakka.decorator;

import benakka.strategy.TarificationStrategy;

public abstract class OptionDecorator implements TarificationStrategy {
    protected TarificationStrategy strategie;
    public OptionDecorator(TarificationStrategy strategie) {
        this.strategie = strategie;
    }
}
