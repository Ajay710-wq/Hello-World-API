package com.example.Hello_world_API;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HelloWorldApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(HelloWorldApiApplication.class, args);
	}

}



/*
Interview Follow-up

They may ask:

How is Java object converted to JSON automatically?

Spring Boot uses:

@RestController
        ↓
Spring MVC
        ↓
HttpMessageConverter
        ↓
Jackson Library
        ↓
JSON Response

When you return:

return new User("John", "Male");

Jackson serializes it into:

{
  "name": "John",
  "gender": "Male"
}

because of the getter methods
 */