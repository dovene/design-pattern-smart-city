package service;


public class PoliceService implements ServiceObserver {
    public void receiveAlert(String alert) {
        System.out.println("Intervention rapide : " + alert);
    }
}
