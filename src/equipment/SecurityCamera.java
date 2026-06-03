package equipment;
public class SecurityCamera implements Equipment {
    String id;
    public SecurityCamera(String id) {
        this.id = id;
    }
    public String getId() { return id; }
    public String getType() { return "Caméra de sécurité"; }
    public String triggerAlert() { return "Mouvement suspect détecté"; }
}
