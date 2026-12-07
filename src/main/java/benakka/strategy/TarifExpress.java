package benakka.strategy;

public class TarifExpress implements TarificationStrategy{
    @Override
    public double calculeTarif(double p, double d) {
        return 10+0.12*d+2*p;
    }
}
