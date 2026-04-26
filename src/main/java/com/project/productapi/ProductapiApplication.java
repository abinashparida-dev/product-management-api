package com.project.productapi;

import com.project.productapi.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProductapiApplication {

	public static void main(String[] args) {

        SpringApplication.run(ProductapiApplication.class, args);
	}



//    @Bean
//    CommandLineRunner run(){
//        return args -> {
//            System.out.println("hiii from spring boot");
//
//        };
//    }
}
