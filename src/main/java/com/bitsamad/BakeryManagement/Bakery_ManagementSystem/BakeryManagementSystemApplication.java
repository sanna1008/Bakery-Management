package com.bitsamad.BakeryManagement.Bakery_ManagementSystem;

import com.bitsamad.BakeryManagement.Bakery_ManagementSystem.entity.CakeBaker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BakeryManagementSystemApplication implements CommandLineRunner {

	CakeBaker cakeBaker;

	BakeryManagementSystemApplication(CakeBaker cakeBaker){
		this.cakeBaker=cakeBaker;
	}

	public static void main(String[] args) {
		SpringApplication.run(BakeryManagementSystemApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		cakeBaker.bakeCake();
	}
}
