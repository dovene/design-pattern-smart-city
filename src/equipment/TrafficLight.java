package equipment;
public class TrafficLight implements Equipment {
    String id;
    public TrafficLight(String id) {
        this.id = id;
    }
    public String getId() { return id; }
    public String getType() { return "Feu de circulation"; }
    public String triggerAlert() { return "Panne de feu"; }
}
