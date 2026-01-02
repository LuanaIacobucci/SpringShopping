package com.shoppingproyect.demoshopping.controller;


import com.shoppingproyect.demoshopping.dto.ProductDTO;
import com.shoppingproyect.demoshopping.model.Product;
import com.shoppingproyect.demoshopping.repository.ProductRepository;
import com.shoppingproyect.demoshopping.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    public static ProductService productService;


    @Autowired
    public ProductRepository productRepository;

    @GetMapping("/getAll")
    public List<ProductDTO> getAllProducts(){
        return productRepository.findAll()
                .stream()
                .map(product -> new ProductDTO(
                        product.getId(),
                        product.getName(),
                        product.getPrice()
                ))
                .toList();
    }


    @GetMapping("/getProduct/{id}")
    public Optional<ProductDTO> getProduct(@PathVariable Long id){
        return productRepository.findById(id)
                .map(product -> new ProductDTO(product.getId(),
                        product.getName(),
                        product.getPrice()));
    }

}
