package equipment;
public class PollutionSensor implements Equipment {
    public String getType() { return "Capteur de pollution"; }
    public String triggerAlert() { return "Seuil de pollution dépassé"; }
}
