package equipment;
public class WeatherStation implements Equipment {
    public String getType() { return "Station météorologique"; }
    public String triggerAlert() { return "Risque d'orage"; }
}
