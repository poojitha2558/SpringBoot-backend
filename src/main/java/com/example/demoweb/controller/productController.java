package com.example.demoweb.controller;

import com.example.demoweb.model.Product;
import com.example.demoweb.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
public class productController {

    @Autowired
    ProductService service;

    @RequestMapping("/products") //by default it is GET method so can use @GetMapping as well
    public List<Product> getProducts(){
        return service.getProducts();
    }

    @RequestMapping("/products/{prodId}")
    public Product getProductById(@PathVariable int prodId){
        return service.getProductById(prodId);
    }

    @PostMapping("/products")
    public void addProduct(@RequestBody Product prod) {
        service.addProduct(prod);
    }

    @PutMapping("/products")
    public void updateProduct(@RequestBody Product prod){
        service.updateProduct(prod);
    }

    @DeleteMapping("/products/{prodId}")
    public void deleteProduct(@PathVariable int prodId) {
        // Logic to delete product (e.g., remove from database)
        service.deleteProduct(prodId);
    }
}
