package service;
import java.util.ArrayList;
import java.util.List;
import equipment.Equipment;

public class MonitoringCenter {
    private List<ServiceObserver> services = new ArrayList<>();

    public void registerService(ServiceObserver s) {
        services.add(s);
    }

    public void notifyServices(String equipmentId, String equipmentType, String alert) {
        for (ServiceObserver s : services) {
            s.receiveAlert(equipmentId, equipmentType, alert);
        }
    }

    public void reportAlert(Equipment e) {
        String alert = e.triggerAlert();
        log.AlertLog.getInstance().addAlert(e.getId(), e.getType(), alert);
        System.out.println("\n--- Alert triggered | ID: " + e.getId() + " | Type: " + e.getType() + " ---");
        System.out.println("  >> " + alert);
        notifyServices(e.getId(), e.getType(), alert);
    }
}
