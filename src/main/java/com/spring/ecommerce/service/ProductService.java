package com.spring.ecommerce.service;

import com.spring.ecommerce.model.Product;
import com.spring.ecommerce.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    public List<Product> getAllProducts(){
        return productRepo.findAll();
    }

    // Finding Product based on id by using Repository's inbuilt method
    public Optional<Product> getProductById(int id) {
        return productRepo.findById(id);
    }
}
