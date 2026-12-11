package com.nivi.ecommerce;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
@RestController @RequestMapping("/api")
public class EcommerceController {
    private final ProductRepository productRepo;
    private final OrderRepository orderRepo;
    public EcommerceController(ProductRepository p, OrderRepository o){this.productRepo=p; this.orderRepo=o;}

    // PRODUCTS
    @GetMapping("/products") public List<Product> getProducts(){return productRepo.findAll();}
    @PostMapping("/products") public Product addProduct(@Valid @RequestBody Product p){return productRepo.save(p);}
    @DeleteMapping("/products/{id}") public String deleteProduct(@PathVariable Long id){productRepo.deleteById(id); return "Product Deleted!";}

    // ORDERS - Business Logic
    @GetMapping("/orders") public List<Order> getOrders(){return orderRepo.findAll();}
    @PostMapping("/orders") public Order placeOrder(@RequestBody Order order){
        Product p = productRepo.findAll().stream().filter(x -> x.getName().equals(order.getProductName())).findFirst().orElseThrow(() -> new RuntimeException("Product not found"));
        if(p.getStock() < order.getQuantity()) throw new RuntimeException("Out of Stock!");
        p.setStock(p.getStock() - order.getQuantity());
        productRepo.save(p);
        order.setTotalAmount(p.getPrice() * order.getQuantity());
        order.setStatus("CONFIRMED");
        return orderRepo.save(order);
    }
}
