package spring_7_DI.controllers;

import org.springframework.stereotype.Controller;
import spring_7_DI.services.GreetingService;
import spring_7_DI.services.GreetingServiceImpl;

@Controller
public class MyController {

    private final GreetingService greetingService;

    public MyController() {
        this.greetingService = new GreetingServiceImpl();
    }

    public String sayHello() {
        System.out.println("I'm in the controller");

        return greetingService.sayGreeting();
    }
}
