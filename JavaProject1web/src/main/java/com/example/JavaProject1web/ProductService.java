package com.example.JavaProject1web;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class ProductService {

    @Autowired
    ProductDB db;

    public List<Product> getAllProducts(){
        return db.findAll();
    }

    public List<Product> getProduct(String name){
        return db.findByName(name);
    }

    public List<Product> getProductsByPlace(String place) {
        return db.findByPlace(place);
    }

    public List<Product> getProductsByType(String type) {
        return db.findByType(type);
    }

    public List<Product> getProductsByWarranty(int warranty) {
        return db.findByWarranty(warranty);
    }

    public void deleteProduct(int id) {
        db.deleteById(id);
    }

    public void updateProductPlace(int id, String place) {
        Product p = db.findById(id).orElse(null);
        if (p != null) {
            p.setPlace(place);
            db.save(p);
        }
    }

    public Product getProductById(int id) {
        return db.findById(id).orElse(null);
    }

    public void addProduct(Product p){
        db.save(p);
    }
}
