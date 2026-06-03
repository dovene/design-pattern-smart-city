package equipment;
public class PollutionSensor implements Equipment {
    String id;

    public PollutionSensor(String id) {
        this.id = id;
    }

    public String getType() { return "Capteur de pollution"; }
    public String triggerAlert() { return "Seuil de pollution dépassé"; }
    public String getId() { return id; }
}
