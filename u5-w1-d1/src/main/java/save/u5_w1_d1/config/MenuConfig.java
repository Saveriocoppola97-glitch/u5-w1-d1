package save.u5_w1_d1.config;

import save.u5_w1_d1.entities.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MenuConfig {

    @Bean
    public Pizza margherita() { return new Pizza("Pizza Margherita", 4.99, 1000); }

    @Bean
    public Pizza hawaian() {
        Pizza p = new Pizza("Hawaian Pizza", 6.00, 1100);
        p.addTopping("Prosciutto");
        p.addTopping("Ananas");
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
        menu.addDrink(lemonade());
        menu.addDrink(sprite());
        return menu;
    }
}