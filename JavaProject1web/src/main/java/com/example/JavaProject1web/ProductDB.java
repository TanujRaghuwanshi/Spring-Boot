package com.example.JavaProject1web;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductDB extends JpaRepository<Product, Integer> {

    List<Product> findByName(String name);
    List<Product> findByPlace(String place);
    List<Product> findByType(String type);
    List<Product> findByWarranty(int warranty);
}

