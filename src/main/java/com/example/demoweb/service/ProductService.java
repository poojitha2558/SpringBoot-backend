package com.example.demoweb.service;
import com.example.demoweb.model.Product;
import com.example.demoweb.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    /*
     * ========================================
     * MIGRATION: In-Memory List → Database (JPA Repository)
     * ========================================
     *
     * WHY WE CHANGED:
     * - Old approach stored data in memory (lost on restart)
     * - New approach persists data in H2 database (permanent storage)
     * - Repository pattern provides built-in CRUD operations
     * - Follows Spring Boot best practices
     */

    // NEW: Using JPA Repository for database operations
    @Autowired
    ProductRepo repo;

    // OLD CODE: In-memory storage using ArrayList
    // This was temporary data - lost when application restarts
    /*
    List<Product> products = new ArrayList<>(Arrays.asList(
        new Product(1, "Laptop", 1000),
        new Product(2, "Smartphone", 700),
        new Product(3, "Tablet", 400))
    );
    */
    public List<Product> getProducts(){
        // OLD: return products;
        // NEW: Fetch from database using JPA's findAll() method
        return repo.findAll();
    }
    public Product getProductById(int prodId){
        /*
        return products.stream()
                       .filter(product -> product.getProdId() == prodId)
                       .findFirst()
                       .orElse(null);
        */
        return repo.findById(prodId).orElse(new Product());
    }

    public void addProduct(Product prod) {
//        if (prod.getProdId() == null) {
//            int maxId = products.stream()
//                    .mapToInt(Product::getProdId)
//                    .max()
//                    .orElse(0);
//            prod.setProdId(maxId + 1);
//        }
//        products.add(prod);

        // - save() method handles both INSERT (new) and UPDATE (existing)
        repo.save(prod);
    }
    public void updateProduct(Product prod) {
//        for (int i = 0; i < products.size(); i++) {
//            if (products.get(i).getProdId().equals(prod.getProdId())) {
//                products.set(i, prod);
//                break;
//            }
//        }
        repo.save(prod);
    }

    public void deleteProduct(int prodId) {
//        products.removeIf(product -> product.getProdId() == prodId);
        repo.deleteById(prodId);
    }
}
