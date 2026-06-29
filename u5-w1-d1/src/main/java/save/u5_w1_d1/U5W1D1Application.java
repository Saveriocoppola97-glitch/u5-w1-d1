package save.u5_w1_d1;

import save.u5_w1_d1.config.MenuConfig;
import save.u5_w1_d1.entities.Menu;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class U5W1D1Application {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(MenuConfig.class);

		Menu menu = (Menu) ctx.getBean("menu");
		menu.printMenu();
		ctx.close();
	}
}