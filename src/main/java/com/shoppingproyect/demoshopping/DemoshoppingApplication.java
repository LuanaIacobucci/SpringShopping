package com.shoppingproyect.demoshopping;

import com.shoppingproyect.demoshopping.model.Product;
import com.shoppingproyect.demoshopping.repository.ProductRepository;
import com.shoppingproyect.demoshopping.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class DemoshoppingApplication {

	@Autowired
	public  static ProductRepository productRepository ;

	public static void main(String[] args) {
		SpringApplication.run(DemoshoppingApplication.class, args);

	}

	@Bean
	CommandLineRunner runner(ProductRepository productRepository){
		return args -> {
			List<Product> productsListInit = new ArrayList<>();

			productRepository.save(new Product("Termo", 12000));
			productRepository.save(new Product("Mate", 1500));
			productRepository.save(new Product("Bombilla", 500));
			productRepository.save(new Product("Taza", 2000));
			productRepository.save(new Product("Cuchara", 400));
			productRepository.save(new Product("Tenedor", 140));

			//productRepository.saveAll(productsListInit);


		};

	}



}
