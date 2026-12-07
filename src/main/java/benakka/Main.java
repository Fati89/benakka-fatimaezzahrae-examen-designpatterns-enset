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
import benakka.strategy.TarifExpress;
import benakka.strategy.TarifStandard;
import benakka.strategy.TarificationStrategy;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan(value = {"benakka"})
public class Main {
    static void main(String[] args) {

        SecurityContext.authenticate("root","1234", new String[]{"ADMIN"});

        Colis colis = new Colis("C001", 5);

        Site s1 = new Site("S1", "Agadir", TypeSite.DEPOT);
        Site s2 = new Site("S2", "Marrakech", TypeSite.CENTRE_TRI);

        Troncon t1 = new Troncon(s1, s2, 250);

        Expedition e = new Expedition(colis);

        System.out.println(e.getEtat().getClass().getSimpleName());

        e.ajouterTroncon(t1);

        e.expedier();
        System.out.println(e.getEtat().getClass().getSimpleName());


        try {
            e.ajouterTroncon(t1);
        } catch (IllegalStateException ex) {
            System.out.println(ex.getMessage());
        }

        // Confirmer la livraison
        e.confirmerLivraison();

        System.out.println(e.getEtat().getClass().getSimpleName());

//        ApplicationContext applicationContext=new AnnotationConfigApplicationContext(Main.class);
//        TarificationStrategy tarificationStrategy=applicationContext.getBean(TarificationStrategy.class);
//        tarificationStrategy.calculeTarif(5,5);
//
//        Site s1 = new Site("S1", "Dépôt Agadir", TypeSite.DEPOT);
//        Site s2 = new Site("S2", "Centre de tri Marrakech", TypeSite.CENTRE_TRI);
//        Site s3 = new Site("S3", "Point relais Casablanca", TypeSite.POINT_RELAIS);
//
//        Colis colis = new Colis("COL001", 5.5);
//
//        Troncon t1 = new Troncon(s1, s2, 250);
//        Troncon t2 = new Troncon(s2, s3, 240);
//
//        Expedition expedition = new Expedition(colis);
//
//        expedition.ajouterTroncon(t1);
//        expedition.ajouterTroncon(t2);
//
//        System.out.println("\n===== TARIFICATION =====");
//        System.out.println("Tarif 1 : " + expedition.estimerCout() + " DH");
//
//        t1.setTarificationStrategy(new TarifExpress());
//
//        System.out.println("Tarif 2 : " + expedition.estimerCout() + " DH");
//
//        AncienCalculateur ancien = new AncienCalculateur();
//        TarificationStrategy adapter = new AncienCalculateurAdapter(ancien);
//        t1.setTarificationStrategy(adapter);
//        System.out.println("Tarif adapté 3 : " + expedition.estimerCout() + " DH");
//
//        t1.setTarificationStrategy(
//                new SuiviRenforce(
//                        new ManutentionSpeciale(
//                                new TarifStandard()
//                        )
//                )
//        );
//        System.out.println("Tarif decoré 4 : " + expedition.estimerCout() + " DH");

    }
}
