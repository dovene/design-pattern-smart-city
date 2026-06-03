package service;


public class PoliceService implements ServiceObserver {
    public void receiveAlert(String equipmentId, String equipmentType, String alert) {
        System.out.println("Intervention rapide | ID: " + equipmentId + " | Type: " + equipmentType + " : " + alert);
    }
}
