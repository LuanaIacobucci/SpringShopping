package com.shoppingproyect.demoshopping.service;

import com.shoppingproyect.demoshopping.dto.ProductDTO;
import com.shoppingproyect.demoshopping.model.Product;
import com.shoppingproyect.demoshopping.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ProductService {
   @Autowired
   public ProductRepository productRepository;


    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(product -> new ProductDTO(
                        product.getId(),
                        product.getName(),
                        product.getPrice()
                ))
                .toList();
    }
}
