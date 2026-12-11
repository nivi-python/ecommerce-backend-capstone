package com.nivi.ecommerce;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String name;
    private String category;
    @Positive private double price;
    private int stock;
    // Getters & Setters
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getName(){return name;} public void setName(String n){this.name=n;}
    public String getCategory(){return category;} public void setCategory(String c){this.category=c;}
    public double getPrice(){return price;} public void setPrice(double p){this.price=p;}
    public int getStock(){return stock;} public void setStock(int s){this.stock=s;}
}
