package benakka.strategy;

public class TarifStandard implements TarificationStrategy{
    @Override
    public double calculeTarif(double p, double d) {
        return 5+0.08*d+1.50*p;
    }
}
