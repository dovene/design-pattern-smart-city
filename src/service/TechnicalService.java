package service;
public class TechnicalService implements ServiceObserver {
    public void receiveAlert(String alert) {
        System.out.println("Maintenance immédiate : " + alert);
    }
}
