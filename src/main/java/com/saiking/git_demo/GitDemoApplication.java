package com.saiking.git_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GitDemoApplication {

	public void addData(String data){
		System.out.println("Data: " + data);
		if(data.equals("Java Sainath")){
			System.out.println("Welcome");
		}
	}
	public static void main(String[] args) {
		SpringApplication.run(GitDemoApplication.class, args);
	}

}
