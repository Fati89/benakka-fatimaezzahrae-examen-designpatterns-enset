package benakka.observer;

public class ServiceInformationClient implements Observer {

    @Override
    public void notifier(String nouvelEtat) {
        System.out.println("Service client : votre expédition est maintenant " + nouvelEtat);
    }
}
