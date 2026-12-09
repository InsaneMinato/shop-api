package dev.shop;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ShopApiApplication {

	private static final Logger logger = LoggerFactory.getLogger(ShopApiApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(ShopApiApplication.class, args);
	}
}
