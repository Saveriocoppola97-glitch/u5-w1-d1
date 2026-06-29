package save.u5_w1_d1;

import save.u5_w1_d1.config.MenuConfig;
import save.u5_w1_d1.entities.Menu;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class U5W1D1Application {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(MenuConfig.class);

		Menu menu = (Menu) context.getBean("menu");
		menu.printMenu();
		context.close();
	}
}