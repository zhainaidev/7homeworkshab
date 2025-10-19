package apppatterns;

public class TeaDrink extends BeverageBase {
    @Override
    protected void brewStep() { System.out.println("Steeping the tea"); }

    @Override
    protected void addCondiments() { System.out.println("Adding lemon"); }
}