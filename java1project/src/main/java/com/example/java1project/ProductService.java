package com.example.java1project;

// import java.util.ArrayList;
import java.util.List;
// import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class ProductService {

    @Autowired
    ProductDB db;
    // public void show(){
    //     System.out.println("hello");
    // }

    // List<Product> products = new ArrayList<>();
    // ProductDB db = new ProductDB();
    
    // public void addProduct(Product p){
    //     // products.add(p);

    //     db.save(p);
    // }

    public List<Product> getAllProducts(){
        return db.findAll();
    }

    // public Product getProduct(String name){
    //     for (Product p : products) {
    //         if (p.getName().equals(name)) {
    //             return p;
    //         }
    //     }
    //     return null;
    // }

    // public List<Product> getProductWithText(String text){

    //     String str = text.toLowerCase();

    //     List<Product> prods = new ArrayList<>();

    //     for (Product p : products) {
    //         String name = p.getName().toLowerCase();
    //         String type = p.getType().toLowerCase();
    //         String place = p.getPlace().toLowerCase();
            
    //         if (name.contains(str) || type.contains(str) || place.contains(str) ) {
    //             prods.add(p);
    //         }
    //     }
    //     return prods;
    // }
}
 