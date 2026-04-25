package com.example.java1project;

// import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Java1projectApplication {
    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(Java1projectApplication.class, args);
       
        // ProductService service = new ProductService();

        // service.addProduct(new Product("Asus Vivobook", "Laptop", "Table", 2022));
        // service.addProduct(new Product("Dell", "Laptop", "Table", 2022));
        // service.addProduct(new Product("HP", "Laptop", "Table", 2022));
        // service.addProduct(new Product("Lenovo", "Laptop", "Table", 2022));
        // service.addProduct(new Product("Acer", "Laptop", "Table", 2022));
        // service.addProduct(new Product("Dell", "Laptop", "Table", 2022));
        // service.addProduct(new Product("Asus Vivobook", "Laptop", "Table", 2022));
        // service.addProduct(new Product("Dell", "Laptop", "Table", 2022));
        // service.addProduct(new Product("HP", "Laptop", "Table", 2022));
        // service.addProduct(new Product("Lenovo", "Laptop", "Table", 2022));
        // service.addProduct(new Product("Acer", "Laptop", "Table", 2022));
        // service.addProduct(new Product("Dell", "Laptop", "Table", 2022));
        // service.addProduct(new Product("Asus Vivobook", "Laptop", "Table", 2022));
        // service.addProduct(new Product("Dell", "Laptop", "Table", 2022));
        // service.addProduct(new Product("HP", "Laptop", "Table", 2022));
        // service.addProduct(new Product("Lenovo", "Laptop", "Table", 2022));
        // service.addProduct(new Product("Acer", "Laptop", "Table", 2022));
        // service.addProduct(new Product("Dell", "Laptop", "Table", 2022));

        // List<Product> products = service.getAllProducts();   
        
        // for (Product p : products) {
        //     System.out.println(p);
        // }

        // System.out.println("==========================================================");
        
        // System.out.println(service.getProduct("Dell"));

        // System.out.println("==========================================================");

        // List<Product> prods = service.getProductWithText("asus");

        // for (Product p : prods) {
        //     System.out.println(p);
        // }

        // System.out.println("end there");

        ProductService service = context.getBean(ProductService.class)  ;

        // service.show();
        service.getAllProducts().forEach(System.out::println);
    }
}