package service;
public class EnvironmentService implements ServiceObserver {
    public void receiveAlert(String alert) {
        System.out.println("Analyse environnementale : " + alert);
    }
}
