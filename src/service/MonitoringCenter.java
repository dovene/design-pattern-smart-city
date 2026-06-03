package service;
import java.util.ArrayList;
import java.util.List;
import equipment.Equipment;

public class MonitoringCenter {
    private List<ServiceObserver> services = new ArrayList<>();

    public void registerService(ServiceObserver s) {
        services.add(s);
    }

    public void notifyServices(String alert) {
        for (ServiceObserver s : services) {
            s.receiveAlert(alert);
        }
    }

    public void reportAlert(Equipment e) {
        String alert = e.triggerAlert();
        log.AlertLog.getInstance().addAlert(e.getType() + ": " + alert);
        System.out.println("\n--- Alerte " + e.getType() + " ---");
        notifyServices(alert);
    }
}
