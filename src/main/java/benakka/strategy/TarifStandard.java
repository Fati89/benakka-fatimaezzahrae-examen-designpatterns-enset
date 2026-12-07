package benakka.strategy;

import benakka.aspects.Log;
import benakka.aspects.SecuredByAsppect;
import org.springframework.stereotype.Component;

@Component
public class TarifStandard implements TarificationStrategy{
    @Override
    @Log
    @SecuredByAsppect(roles = {"ADMIN"})
    public double calculeTarif(double p, double d) {
        System.out.println("cette methode est effectué");
        return 5+0.08*d+1.50*p;
    }
}
