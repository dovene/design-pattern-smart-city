package service;
public interface ServiceObserver {
    void receiveAlert(String equipmentId, String equipmentType, String alert);
}
