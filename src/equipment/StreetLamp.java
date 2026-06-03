package equipment;
public class StreetLamp implements Equipment {
    public String getType() { return "Éclairage public"; }
    public String triggerAlert() { return "Lampe défectueuse"; }
}
