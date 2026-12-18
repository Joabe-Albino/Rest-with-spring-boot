package br.com.joabe.Rest_with_spring_boot.controller;

import br.com.joabe.Rest_with_spring_boot.model.Greeting;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.atomic.AtomicLong;

@RestController
public class GreetingController {

    public static final String template = "Hello, %s!";
    public AtomicLong atomicLong = new AtomicLong();


    @RequestMapping("/greeting")
    public Greeting greeting(
            @RequestParam(value = "name", defaultValue = "World")
            String name
    ){
        return new Greeting(atomicLong.incrementAndGet(), String.format(template, name));
    }


}
