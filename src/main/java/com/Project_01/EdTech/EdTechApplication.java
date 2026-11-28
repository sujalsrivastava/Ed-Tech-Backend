package com.Project_01.EdTech;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EdTechApplication {

	public static void main(String[] args) {
		System.out.println(
				"Cloudinary variable available: " +
						(System.getenv("CLOUDINARY_CLOUD_NAME") != null)
		);
		SpringApplication.run(EdTechApplication.class, args);
	}

}
