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
        Equipment traffic   = EquipmentFactory.create("traffic", "T1");
        Equipment lamp      = EquipmentFactory.create("lamp", "L1");
        Equipment pollution = EquipmentFactory.create("pollution", "P1");
        Equipment camera    = EquipmentFactory.create("camera", "C1");
        Equipment weather   = EquipmentFactory.create("weather", "W1");

        Equipment traffic2  = EquipmentFactory.create("traffic", "T2");
        Equipment lamp2      = EquipmentFactory.create("lamp", "L2");
        Equipment pollution2 = EquipmentFactory.create("pollution", "P2");
        Equipment camera2    = EquipmentFactory.create("camera", "C2");
        Equipment weather2   = EquipmentFactory.create("weather", "W2");


        // Observer - centrale + services
        MonitoringCenter center = new MonitoringCenter();
        center.registerService(new PoliceService());
        center.registerService(new TechnicalService());
        center.registerService(new EnvironmentService());
        center.registerService(new MayorDashboard());

        // Simulation : 5 alertes
        center.reportAlert(traffic);
        center.reportAlert(traffic2);
        center.reportAlert(lamp);
        center.reportAlert(lamp);
        center.reportAlert(pollution);
        center.reportAlert(camera);
        center.reportAlert(weather);

        // Journal
        AlertLog.getInstance().printHistory();
        System.out.println("\nTotal des alertes: " + AlertLog.getInstance().getAlertCount());
    }
}
