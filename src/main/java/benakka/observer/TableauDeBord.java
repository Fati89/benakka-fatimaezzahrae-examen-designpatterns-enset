package benakka.observer;

public class TableauDeBord implements Observer {

    @Override
    public void notifier(String nouvelEtat) {
        System.out.println("Tableau de bord : nouvel état = " + nouvelEtat);
    }
}
