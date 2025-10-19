package apppatterns;

public class CoffeeDrink extends BeverageBase {
    private final boolean wantExtras;

    public CoffeeDrink(boolean wantExtras) { this.wantExtras = wantExtras; }

    @Override
    protected void brewStep() { System.out.println("Brewing coffee"); }

    @Override
    protected void addCondiments() { System.out.println("Adding sugar and milk"); }

    @Override
    protected boolean customerWantsCondiments() { return wantExtras; }
}