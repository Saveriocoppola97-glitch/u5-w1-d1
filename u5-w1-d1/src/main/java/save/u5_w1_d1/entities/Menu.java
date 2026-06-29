package save.u5_w1_d1.entities;

import java.util.ArrayList;
import java.util.List;

public class Menu {
    private final List<Pizza> pizze = new ArrayList<>();
    private final List<Drink> drinks = new ArrayList<>();

    public void addPizza(Pizza p) { this.pizze.add(p); }
    public void addDrink(Drink d) { this.drinks.add(d); }

    public void printMenu() {
        System.out.println("--- MENU PIZZERIA ---");
        System.out.println("PIZZE:");
        for (Pizza p : pizze) System.out.println(p.getName() + " | Cal: " + p.getCalories() + " | €" + p.getPrice());
        System.out.println("BEVANDE:");
        for (Drink d : drinks) System.out.println(d.getName() + " | Cal: " + d.getCalories() + " | €" + d.getPrice());
    }
}