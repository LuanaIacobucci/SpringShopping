package com.shoppingproyect.demoshopping.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class ProductDTO {

    private Long id;

    private String name;

    private String description;


    private double price;

    private String size;

    private String pictureUrl;

    public  ProductDTO(){}

    public ProductDTO(Long id, String name, String description, double price, String size, String pictureUrl) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.size = size;
        this.pictureUrl = pictureUrl;
    }

    public ProductDTO( String name, String description, double price, String size, String pictureUrl) {

        this.name = name;
        this.description = description;
        this.price = price;
        this.size = size;
        this.pictureUrl = pictureUrl;
    }

    public ProductDTO(Long id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;

    }

    public ProductDTO(String name, double price) {
        this.name = name;
        this.price = price;

    }


    public String getPictureUrl() {
        return pictureUrl;
    }

    public void setPictureUrl(String pictureUrl) {
        this.pictureUrl = pictureUrl;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }
}
