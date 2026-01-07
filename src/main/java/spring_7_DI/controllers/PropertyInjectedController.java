package spring_7_DI.controllers;

import spring_7_DI.services.GreetingService;

public class PropertyInjectedController {

    GreetingService greetingService;

    public String SayHello() {
        return greetingService.sayGreeting();
    }
}
