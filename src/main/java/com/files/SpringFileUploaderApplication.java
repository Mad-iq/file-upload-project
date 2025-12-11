package com.files;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.files.service.FileStorageService;

import jakarta.annotation.Resource;

@SpringBootApplication
public class SpringFileUploaderApplication implements CommandLineRunner{
	
	 @Resource
	  FileStorageService storageService;

	public static void main(String[] args) {
		SpringApplication.run(SpringFileUploaderApplication.class, args);
	}
	
	  @Override
	  public void run(String... arg) throws Exception {
	    storageService.init();
	  }

}


//It runs some code automatically at startup using CommandLineRunner.
//It calls storageService.init() to create the uploads/ folder as soon as the app starts.
