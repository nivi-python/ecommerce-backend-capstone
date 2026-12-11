package com.nivi.ecommerce;
import jakarta.persistence.*;
@Entity @Table(name="orders")
public class Order {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String customerName;
    private String productName;
    private int quantity;
    private double totalAmount;
    private String status = "PLACED";
    // Getters & Setters - same maadhiri podu ma
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getCustomerName(){return customerName;} public void setCustomerName(String s){this.customerName=s;}
    public String getProductName(){return productName;} public void setProductName(String s){this.productName=s;}
    public int getQuantity(){return quantity;} public void setQuantity(int q){this.quantity=q;}
    public double getTotalAmount(){return totalAmount;} public void setTotalAmount(double t){this.totalAmount=t;}
    public String getStatus(){return status;} public void setStatus(String s){this.status=s;}
}
