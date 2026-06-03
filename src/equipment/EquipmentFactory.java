package equipment;

public class EquipmentFactory {
    public static Equipment create(String type, String id) {
        switch (type.toLowerCase()) {
            case "traffic":   return new TrafficLight(id);
            case "lamp":      return new StreetLamp(id);
            case "pollution": return new PollutionSensor(id);
            case "camera":    return new SecurityCamera(id);
            case "weather":   return new WeatherStation(id);
            default: throw new IllegalArgumentException("Unknown equipment type: " + type);
        }
    }
}
