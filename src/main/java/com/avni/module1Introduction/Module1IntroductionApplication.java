package com.avni.module1Introduction;

import com.avni.module1Introduction.impl.EmailNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {

	//@Autowired now not needed because below i used constructor DI and in this @autowired is optional
	//final NotificationService notificationServiceobj; //field dependency injection

//	public Module1IntroductionApplication(
//			@Qualifier("SmsNotif")NotificationService notificationServiceobj){//way to implement @Qualifier annotation


//	public Module1IntroductionApplication(NotificationService notificationServiceobj){
//         this.notificationServiceobj = notificationServiceobj; //constructor DI//preffered way
//		//this.xx meaning here you have initialised it and once you use final keyword it can not change anywhere
//		// it can only modify inside constructor only.
//
//	}

	@Autowired
	Map<String, NotificationService> notificationServiceMap = new HashMap<>(); //to get all beans

	public static void main(String[] args) {
		SpringApplication.run(Module1IntroductionApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		//notificationServiceobj.send("hello");
		for(var notificationService: notificationServiceMap.entrySet()){ //to get all beans
			System.out.println(notificationService.getKey());  //to get all beans
			notificationService.getValue().send("hello");  //to get all beans
		}
}
}
