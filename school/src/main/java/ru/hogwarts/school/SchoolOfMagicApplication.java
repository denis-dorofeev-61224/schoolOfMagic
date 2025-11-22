package ru.hogwarts.school;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import ru.hogwarts.school.model.Faculty;
import ru.hogwarts.school.model.Student;

@SpringBootApplication
public class SchoolOfMagicApplication {

	public static void main(String[] args) {

		SpringApplication.run(SchoolOfMagicApplication.class, args);
		System.out.println(" Welcome in a school of magic, my new young Padawan!!");
		System.out.println("======================================================");


	}

}
