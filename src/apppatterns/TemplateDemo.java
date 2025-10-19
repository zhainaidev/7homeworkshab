package apppatterns;

public class TemplateDemo {
    public static void main(String[] args) {
        BeverageBase tea = new TeaDrink();
        BeverageBase coffeeWith = new CoffeeDrink(true);
        BeverageBase coffeeWithout = new CoffeeDrink(false);

        System.out.println("Tea:");
        tea.prepare();
        System.out.println();

        System.out.println("Coffee with extras:");
        coffeeWith.prepare();
        System.out.println();

        System.out.println("Coffee without extras:");
        coffeeWithout.prepare();
    }
}