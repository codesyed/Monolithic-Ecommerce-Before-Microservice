package com.mircroserviceapp.ecom;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EcomApplication {

	public static void main(String[] args) {
        System.out.println("Hi");
		SpringApplication.run(EcomApplication.class, args);
        System.out.println("Bi");
	}

}
