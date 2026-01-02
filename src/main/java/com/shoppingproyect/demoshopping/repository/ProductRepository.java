package com.shoppingproyect.demoshopping.repository;

import com.shoppingproyect.demoshopping.model.Product;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


import org.springframework.data.repository.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@EnableJpaRepositories

public interface ProductRepository extends Repository<Product, Long> {

    Product findById(Long id);

    List<Product> findAll();


}
