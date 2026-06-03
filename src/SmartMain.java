import equipment.Equipment;
import equipment.EquipmentFactory;
import log.AlertLog;
import service.EnvironmentService;
import service.MayorDashboard;
import service.MonitoringCenter;
import service.PoliceService;
import service.TechnicalService;

public class SmartMain {
    public static void main(String[] args) {

        // Factory - Création des équipements
        Equipment traffic   = EquipmentFactory.create("traffic");
        Equipment lamp      = EquipmentFactory.create("lamp");
        Equipment pollution = EquipmentFactory.create("pollution");
        Equipment camera    = EquipmentFactory.create("camera");
        Equipment weather   = EquipmentFactory.create("weather");

        // Observer - centrale + services
        MonitoringCenter center = new MonitoringCenter();
        center.registerService(new PoliceService());
        center.registerService(new TechnicalService());
        center.registerService(new EnvironmentService());
        center.registerService(new MayorDashboard());

        // Simulation : 5 alertes
        center.reportAlert(traffic);
        center.reportAlert(lamp);
        center.reportAlert(pollution);
        center.reportAlert(camera);
        center.reportAlert(weather);

        // Journal
        AlertLog.getInstance().printHistory();
        System.out.println("\nTotal des alertes: " + AlertLog.getInstance().getAlertCount());
    }
}
