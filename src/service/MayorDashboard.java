package service;
public class MayorDashboard implements ServiceObserver {
    public void receiveAlert(String equipmentId, String equipmentType, String alert) {
        System.out.println("Rapport au maire | ID: " + equipmentId + " | Type: " + equipmentType + " : " + alert);
    }
}
