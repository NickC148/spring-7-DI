package spring_7_DI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import spring_7_DI.controllers.MyController;

@SpringBootApplication
public class Spring7DiApplication {

	public static void main(String[] args) {

		ApplicationContext ctx = SpringApplication.run(Spring7DiApplication.class, args);

		MyController controller = ctx.getBean(MyController.class);

		System.out.println("In the Main Method");

		System.out.println(controller.sayHello());
	}

}
