package save.u5_w1_d1.entities;

import java.util.ArrayList;
import java.util.List;

public class Pizza implements MenuItem {
    private final String name;
    private final double price;
    private final int calories;
    private final List<String> toppings = new ArrayList<>();

    public Pizza(String name, double price, int calories) {
        this.name = name;
        this.price = price;
        this.calories = calories;
    }

    public void addTopping(String topping) {
        toppings.add(topping); }

    @Override
    public String getName() {
        return name + (toppings.isEmpty() ? "" : " con " + String.join(", ", toppings));
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public int getCalories() {
        return calories;
    }

    @Override
    public String toString() {
        return "Pizza{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", calories=" + calories +
                ", toppings=" + toppings +
                '}';
    }
}