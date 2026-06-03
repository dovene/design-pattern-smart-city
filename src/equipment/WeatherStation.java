package equipment;
public class WeatherStation implements Equipment {
    String id;
    public WeatherStation(String id) {
        this.id = id;
    }
    public String getId() { return id; }
    public String getType() { return "Station météorologique"; }
    public String triggerAlert() { return "Risque d'orage"; }
}
