package apppatterns;

public class LightDevice {
    private final String name;
    private boolean on;

    public LightDevice(String name) { this.name = name; }

    public void switchOn() {
        on = true;
        System.out.println(name + " light is ON");
    }

    public void switchOff() {
        on = false;
        System.out.println(name + " light is OFF");
    }

    public boolean isOn() { return on; }
}