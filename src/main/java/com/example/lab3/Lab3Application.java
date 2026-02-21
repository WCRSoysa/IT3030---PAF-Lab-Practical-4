package com.example.lab3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;




@SpringBootApplication
@RestController

public class Lab3Application {

	public static void main(String[] args) {
		SpringApplication.run(Lab3Application.class, args);
	}

	 @GetMapping("/")
    public String home() {
        return "Hello world!";
	}

	@GetMapping("/about")
	public String about() {
		return "This is my first Spring Boot Lab 3 project!";
	}

	//Lab3 - Part3 - Self Guide Activity 
	//Step 3.1 - Modify the above file to respond to an endpoint “/hello”.
	//Step 3.2 - Then, modify the method to display a name passed on as a Query Parameter along with Hello.
	@GetMapping("/hello")
	public String hello(@RequestParam String name) {
		return "Hello " + name;
	}


	//Lab 4 - Exercise: Create a Custom Greeting Endpoint
	//Step 4.1 - Create /greet endpoint
	@GetMapping("/greet")
	public String greet() {
		return "Welcome to Spring Boot!";
	}

	//Step 4.2 - Extend the endpoint to accept a path variable for a personalized greeting:
	@GetMapping("/greet/{name}")
	public String greetUser(
			@PathVariable String name,
			@RequestParam(required = false) String message
			) {
		if (message == null || message.trim().isEmpty()) {
			return "Hello " + name + "! Welcome to Spring Boot!";
		}
		return "Hello " + name + "! " + message;
	}
}
