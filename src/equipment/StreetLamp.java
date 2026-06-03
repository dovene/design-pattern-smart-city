package equipment;
public class StreetLamp implements Equipment {
    String id;
    public StreetLamp(String id) {
        this.id = id;
    }
    public String getId() { return id; }
    public String getType() { return "Éclairage public"; }
    public String triggerAlert() { return "Lampe défectueuse"; }
}
