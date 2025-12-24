package com.springfirst.Employee_HR_Management_Rest_API;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
   
    	@SpringBootApplication
    	@ComponentScan(basePackages = {"com.springfirst.Employee_HR_Management_Rest_API","com.controller","com.model"})
    	public class App {

    	    public static void main(String[] args) {
    	        SpringApplication.run(App.class, args);
    	    }
    	
    }

