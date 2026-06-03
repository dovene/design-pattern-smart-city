package equipment;

public class EquipmentFactory {
    public static Equipment create(String type) {
        switch (type.toLowerCase()) {
            case "traffic":   return new TrafficLight();
            case "lamp":      return new StreetLamp();
            case "pollution": return new PollutionSensor();
            case "camera":    return new SecurityCamera();
            case "weather":   return new WeatherStation();
            default: throw new IllegalArgumentException("Unknown equipment type: " + type);
        }
    }
}
