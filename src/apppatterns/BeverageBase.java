package apppatterns;

public abstract class BeverageBase {
    public final void prepare() {
        heatWater();
        brewStep();
        pourStep();
        if (customerWantsCondiments()) addCondiments();
    }

    private void heatWater() { System.out.println("Boiling water"); }
    protected abstract void brewStep();
    private void pourStep() { System.out.println("Pouring into cup"); }
    protected abstract void addCondiments();
    protected boolean customerWantsCondiments() { return true; }
}