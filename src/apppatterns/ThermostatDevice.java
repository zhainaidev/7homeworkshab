package apppatterns;

public class ThermostatDevice {
    private final String tag;
    private int temperature;

    public ThermostatDevice(String tag, int initial) { this.tag = tag; this.temperature = initial; }

    public void increase(int d) {
        temperature += d;
        System.out.println(tag + " temperature set to " + temperature);
    }

    public void decrease(int d) {
        temperature -= d;
        System.out.println(tag + " temperature set to " + temperature);
    }

    public int getTemperature() { return temperature; }
}