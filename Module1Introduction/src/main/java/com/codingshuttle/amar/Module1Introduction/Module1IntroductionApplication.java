package com.codingshuttle.amar.Module1Introduction;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {

//	@Autowired
	final NotificationService notificationServiceObj; // dependency injection

	public Module1IntroductionApplication(NotificationService notificationServiceObj) {
		this.notificationServiceObj = notificationServiceObj; // constructor dependency injection (preferred)
	}

	public static void main(String[] args) {
		SpringApplication.run(Module1IntroductionApplication.class, args);



	}


	@Override
	public void run(String... args) {

//		NotificationService notificationServiceObj = new EmailNotificationService();

		notificationServiceObj.send("Hello Amar");




		}


	}

