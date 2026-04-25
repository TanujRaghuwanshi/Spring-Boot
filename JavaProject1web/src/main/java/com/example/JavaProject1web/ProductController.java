package com.example.JavaProject1web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class ProductController {

    @Autowired
    ProductService service;

    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return service.getAllProducts();
    }

    @GetMapping("/product/{name}")
    public List<Product> getProducts(@PathVariable("name") String name){
        return service.getProduct(name);
    }

    @PostMapping("/product")
    public void addProduct(@RequestBody Product p){
        service.addProduct(p); 
    }

    @GetMapping("/products/place/{place}")
    public List<Product> getProductsByPlace(@PathVariable("place") String place) {
        return service.getProductsByPlace(place);
    }

    @GetMapping("/products/type/{type}")
    public List<Product> getProductsByType(@PathVariable("type") String type) {
        return service.getProductsByType(type);
    }

    @GetMapping("/products/warranty/{warranty}")
    public List<Product> getProductsByWarranty(@PathVariable("warranty") int warranty) {
        return service.getProductsByWarranty(warranty);
    }

    @PutMapping("/product/{id}/place/{place}")
    public void updateProductPlace(@PathVariable("id") int id, @PathVariable("place") String place) {
        service.updateProductPlace(id, place);
    }

    @DeleteMapping("/product/{id}")
    public void deleteProduct(@PathVariable("id") int id) {
        service.deleteProduct(id);
    }
}
