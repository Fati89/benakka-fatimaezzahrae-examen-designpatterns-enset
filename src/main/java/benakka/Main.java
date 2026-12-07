package benakka;


import benakka.adapter.AncienCalculateur;
import benakka.adapter.AncienCalculateurAdapter;
import benakka.aspects.SecurityContext;
import benakka.decorator.ManutentionSpeciale;
import benakka.decorator.SuiviRenforce;
import benakka.enums.TypeSite;
import benakka.model.Colis;
import benakka.model.Expedition;
import benakka.model.Site;
import benakka.model.Troncon;
import benakka.observer.Observer;
import benakka.observer.ServiceInformationClient;
import benakka.observer.TableauDeBord;
import benakka.strategy.TarifExpress;
import benakka.strategy.TarifStandard;
import benakka.strategy.TarificationStrategy;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan(value = {"benakka"})
public class Main {
    static void main(String[] args) {


        Colis colis = new Colis("C001", 5);
        Expedition e = new Expedition(colis);
        Observer dashboard = new TableauDeBord();
        Observer serviceClient = new ServiceInformationClient();
        e.abonner(dashboard);
        e.abonner(serviceClient);
        Site s1 = new Site("S1", "Agadir", TypeSite.DEPOT);
        Site s2 = new Site("S2", "Marrakech", TypeSite.CENTRE_TRI);

        Troncon t1 = new Troncon(s1, s2, 250);

        e.ajouterTroncon(t1);
        e.expedier();
        e.desabonner(serviceClient);
        e.confirmerLivraison();
    }

}
