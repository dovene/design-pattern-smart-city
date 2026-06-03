package service;
public class EnvironmentService implements ServiceObserver {
    public void receiveAlert(String equipmentId, String equipmentType, String alert) {
        System.out.println("Analyse environnementale | ID: " + equipmentId + " | Type: " + equipmentType + " : " + alert);
    }
}
