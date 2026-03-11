package com.example.demo.controller;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;


    @PostMapping("/add")
    public Product addProduct(@RequestBody Product product){
        return productRepository.save(product);
    }


    @GetMapping("/all")
    public Iterable<Product> getAll(){
        return productRepository.findAll();
    }
}