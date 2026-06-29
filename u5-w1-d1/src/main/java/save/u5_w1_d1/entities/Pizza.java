package save.u5_w1_d1.entities;

import java.util.ArrayList;
import java.util.List;

public class Pizza implements MenuItem {
    private String name;
    private double price;
    private int calories;
    private List<String> toppings = new ArrayList<>();

    public Pizza(String name, double price, int calories) {
        this.name = name;
        this.price = price;
        this.calories = calories;
    }

    public void addTopping(String topping) { toppings.add(topping); }

    @Override
    public String getName() {
        return name + (toppings.isEmpty() ? "" : " con " + String.join(" e ", toppings));
    }

    @Override
    public double getPrice() { return price; }
    @Override
    public int getCalories() { return calories; }
}