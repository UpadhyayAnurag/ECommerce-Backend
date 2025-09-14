package com.spring.ecommerce.repo;

import com.spring.ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> {

    @Query("Select p from Product p where " +
            "LOWER(p.name) like LOWER(concat('%', :keyword , '%')) OR " +
            "LOWER(p.description) like LOWER(concat('%', :keyword , '%')) OR " +
            "LOWER(p.brand) like LOWER(concat('%', :keyword, '%')) OR "+
            "LOWER(p.category) like LOWER(concat('%', :keyword, '%')) OR "+
            "LOWER(p.name) like LOWER(concat('%', :keyword, '%'))"
    )
    List<Product> searchProduct(String keyword);
}
