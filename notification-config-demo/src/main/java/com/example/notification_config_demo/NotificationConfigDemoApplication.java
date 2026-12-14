
package com.example.notification_config_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class NotificationConfigDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(
				NotificationConfigDemoApplication.class,
				args
		);
	}
}
