package log;
import java.util.ArrayList;
import java.util.List;

public class AlertLog {
    private static AlertLog instance;
    private List<String> alerts = new ArrayList<>();

    private AlertLog() {}

    public static AlertLog getInstance() {
        if (instance == null) {
            instance = new AlertLog();
        }
        return instance;
    }

    public void addAlert(String alert) {
        alerts.add(alert);
    }

    public void printHistory() {
        System.out.println("\n--- Journal des alertes ---");
        for (int i = 0; i < alerts.size(); i++) {
            System.out.println((i + 1) + ". " + alerts.get(i));
        }
    }

    public int getAlertCount() {
        return alerts.size();
    }
}
