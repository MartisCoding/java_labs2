package com.example.spring_lab3_notifications;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

import com.example.spring_lab3_notifications.config.SecurityConfig;

@SpringBootApplication
@Import({SecurityConfig.class})
public class SpringLab3NotificationsApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringLab3NotificationsApplication.class, args);
	}

}
