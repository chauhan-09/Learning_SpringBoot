package com.learningspringboot.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LearningSpringBootApplication implements CommandLineRunner{

	public static void main(String[] args) {

		SpringApplication.run(LearningSpringBootApplication.class, args); //this is executing first
		System.out.println("Learning SpringBoot!");
	}

//	@Autowired
	private final RazorPayService razorPayService;     //field injection

	public LearningSpringBootApplication(RazorPayService razorPayService) { // constructor injection
		this.razorPayService = razorPayService;
	}

	//we can make object private final using constructor injection only
	//DI supports loose coupling

	@Override
	public void run(String... args) throws Exception {
		 System.out.println(razorPayService.pay());
	}


}
