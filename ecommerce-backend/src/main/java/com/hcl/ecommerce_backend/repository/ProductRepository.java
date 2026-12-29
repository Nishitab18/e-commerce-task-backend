package com.hcl.ecommerce_backend.repository;

import com.hcl.ecommerce_backend.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    List<Product> findByTitle(String title);

    List<Product> findByPrice(Double price);

    List<Product> findByTitleAndPrice(@Param("title") String title,
                                      @Param("price") Double price);

    List<Product> findByTitleContainingIgnoreCase(@Param("title") String title);

    List<Product> findByCategory(String category);

}
