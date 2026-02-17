package com.avni.module1Introduction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {

	@Autowired
	PaymentService paymentServiceObj;

	@Autowired
	PaymentService paymentServiceObj1;

	public static void main(String[] args) {
		SpringApplication.run(Module1IntroductionApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println(paymentServiceObj.hashCode());
		System.out.println(paymentServiceObj1.hashCode());//singleton method so only object will create and we can check if only the same object has been created by checking their hashcode


		paymentServiceObj.pay();
		paymentServiceObj1.pay();
	}
}
