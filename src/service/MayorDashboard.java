package service;
public class MayorDashboard implements ServiceObserver {
    public void receiveAlert(String alert) {
        System.out.println("Rapport au maire : " + alert);
    }
}
