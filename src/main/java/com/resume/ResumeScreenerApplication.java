package com.resume;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ResumeScreenerApplication {

	public static void main(String[] args) {
		IO.println("Hello Boot");
		SpringApplication.run(ResumeScreenerApplication.class, args);
	}

}
