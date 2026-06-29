package save.u5_w1_d1.config;

import save.u5_w1_d1.entities.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MenuConfig {

    @Bean
    public Pizza margherita() { return new Pizza("Pizza Margherita", 5.00, 1000); }

    @Bean
    public Pizza hawaian() {
        Pizza p = new Pizza("Hawaian", 6.00, 1100);
        p.addTopping("Prosciutto");
        p.addTopping("Ananas");
        return p;
    }
    public Pizza bufala() {
        Pizza p = new Pizza("Margherita", 8.00, 900);
        p.addTopping("Mozzarella di Bufala");
        return p;
    }

    @Bean
    public Drink lemonade() {
        return new Drink("Coca-cola", 1.00, 150); }
    public Drink sprite() {
        return new Drink("Sprite",1.50,200);
    }

    @Bean
    public Menu menu() {
        Menu menu = new Menu();
        menu.addPizza(margherita());
        menu.addPizza(hawaian());
        menu.addPizza(bufala());
        menu.addDrink(lemonade());
        menu.addDrink(sprite());
        return menu;
    }
}