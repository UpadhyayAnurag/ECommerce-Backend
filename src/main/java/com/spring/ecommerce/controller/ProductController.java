package com.spring.ecommerce.controller;

import com.spring.ecommerce.model.Product;
import com.spring.ecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

@RequestMapping("/api")
@RestController()
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {
        return new ResponseEntity<>(productService.getAllProducts(),HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Optional<Product>> getProductById(@PathVariable("id") int id){
        Optional<Product> product = productService.getProductById(id);
        if(product.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else{
        return new ResponseEntity<>(product, HttpStatus.OK);
        }
    }

    @PostMapping("/admin/product")  // Changed endpoint to allow only Admins to access this
    public ResponseEntity<?> addProduct(@RequestPart("product") Product product, @RequestPart("imageFile") MultipartFile image){
        try{
            Product savedProduct = productService.addOrUpdateProduct(product, image);
            return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
        }catch (Exception exception){
            return new ResponseEntity<>(exception.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //Logic can also be moved to service to make it cleaner
    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte[]> getProductImage(@PathVariable("productId") int productId){
            Optional<Product> product = productService.getProductById(productId);
            if(product.isEmpty()){
                return new ResponseEntity<>((HttpStatus.NOT_FOUND));
            }
            else{
                return new ResponseEntity<>(product.get().getImageData(), HttpStatus.OK);
            }
    }

    // Update
    @PutMapping("/admin/product/{id}") // Changed endpoint to allow only Admins to access this
    public ResponseEntity<String> updateProduct(@PathVariable("id") int id, @RequestPart("product") Product product, @RequestPart("imageFile") MultipartFile image){
        try{
            productService.addOrUpdateProduct(product, image);
            return new ResponseEntity<>("Product Updated Successfully", HttpStatus.OK);
        }catch(Exception exception){
            return new ResponseEntity<>(exception.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // Delete
    @DeleteMapping("/admin/product/{id}") // Changed endpoint to allow only Admins to access this
    public ResponseEntity<String> deleteProduct(@PathVariable("id") int productId){
        if(productService.deleteProduct(productId)){
            return new ResponseEntity<>("Product Deleted Successfully", HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>("Product Not Deleted Successfully", HttpStatus.NOT_FOUND);
        }
    }

    // Search
    @GetMapping("/product/search")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam("keyword") String keyword){
        List<Product> products = productService.searchProduct(keyword);
        if(products.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else{
            return new ResponseEntity<>(products, HttpStatus.OK);
        }
    }
}
