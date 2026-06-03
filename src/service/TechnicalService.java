package service;
public class TechnicalService implements ServiceObserver {
    public void receiveAlert(String equipmentId, String equipmentType, String alert) {
        System.out.println("Maintenance immédiate | ID: " + equipmentId + " | Type: " + equipmentType + " : " + alert);
    }
}
