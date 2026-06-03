package equipment;
public class SecurityCamera implements Equipment {
    public String getType() { return "Caméra de sécurité"; }
    public String triggerAlert() { return "Mouvement suspect détecté"; }
}
