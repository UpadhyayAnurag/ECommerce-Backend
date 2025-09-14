package com.spring.ecommerce.service;

import com.spring.ecommerce.model.Product;
import com.spring.ecommerce.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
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

    public Product addOrUpdateProduct(Product product, MultipartFile image) throws IOException {
        product.setImageName(image.getOriginalFilename());
        product.setImageType(image.getContentType());
        product.setImageData(image.getBytes());
        return productRepo.save(product);
    }

    public boolean deleteProduct(int id) {
        Optional<Product> product = productRepo.findById(id);
        if(product.isPresent()){
            productRepo.deleteById(id);
            return true;
        }
        else{
            return false;
        }
    }

    public List<Product> searchProduct(String keyword) {
        return productRepo.searchProduct(keyword);
    }
}
