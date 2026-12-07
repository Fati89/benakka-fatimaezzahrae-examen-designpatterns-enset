package benakka.decorator;

import benakka.strategy.TarificationStrategy;

public abstract class OptionDecorator implements TarificationStrategy {
    abstract double ajouterCout(double cout);
}
