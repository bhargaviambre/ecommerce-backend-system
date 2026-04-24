package com.example.ecommerce.controller;

import com.example.ecommerce.entity.Product;
import com.example.ecommerce.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository repo;

    @PostMapping("/add")
    public String addProduct(@RequestBody Product product){
        repo.save(product);
        return "Product added successfully";
    }

    @GetMapping("/all")
    public List<Product> getAllProducts(){
        return repo.findAll();
    }

    @GetMapping("/test")
    public String test(){
        return "API working";
    }

    @GetMapping("/insert")
    public String insertProduct(){

        Product p = new Product();

        p.setName("Laptop");
        p.setDescription("Gaming Laptop");
        p.setPrice(75000);
        p.setQuantity(5);

        repo.save(p);

        return "Product inserted";
    }

    @GetMapping("/update/{id}")
    public String updateProduct(@PathVariable int id){

        Product product = repo.findById(id).orElse(null);

        if(product!=null){
            product.setPrice(80000);
            product.setQuantity(10);

            repo.save(product);

            return "Product Updated";
        }

        return "Product Not Found";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable int id){

        repo.deleteById(id);

        return "Product Deleted";
    }
}