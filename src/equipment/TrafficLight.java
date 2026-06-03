package equipment;
public class TrafficLight implements Equipment {
    public String getType() { return "Feu de circulation"; }
    public String triggerAlert() { return "Panne de feu"; }
}
