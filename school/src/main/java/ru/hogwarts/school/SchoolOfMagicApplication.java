package ru.hogwarts.school;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SchoolOfMagicApplication {

	public static void main(String[] args) {

		SpringApplication.run(SchoolOfMagicApplication.class, args);
		System.out.println(" Welcome in a school of magic, my new young Padawan!!");
	}

}
