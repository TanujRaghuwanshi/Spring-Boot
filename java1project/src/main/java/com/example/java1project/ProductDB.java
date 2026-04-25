package com.example.java1project;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductDB extends JpaRepository<Product, Integer> {

    
}













//  BY USING JDBC CONNECTOR
 
// import java.sql.Connection;
// import java.sql.DriverManager;
// import java.sql.PreparedStatement;
// import java.util.ArrayList;
// import java.util.List;
// import java.sql.ResultSet;

// public class ProductDB {

    // Connection conn = null;

    // public ProductDB() {
    //     try {
    //         conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/learning?useSSL=false&serverTimezone=UTC", "root", "root");
    //     } catch (Exception e) {
    //         e.printStackTrace();
    //     }
    // }

    // public void save(Product p) {
    //    String query = "INSERT INTO project1 (name, type, place, warranty) VALUES (?, ?, ?, ?)";

    //    try {
    //     PreparedStatement ps = conn.prepareStatement(query);
    //     ps.setString(1, p.getName());
    //     ps.setString(2, p.getType());
    //     ps.setString(3, p.getPlace());
    //     ps.setInt(4, p.getWarranty());
    //     ps.executeUpdate();
    //    } catch (Exception e) {
    //     e.printStackTrace();
    //    }
    // }

    // public List<Product> getAllProducts() {
    //     List<Product> products = new ArrayList<>();

    //     String query = "SELECT name, type, place, warranty FROM project1";

    //     try {
    //         PreparedStatement ps = conn.prepareStatement(query);
    //         ResultSet rs = ps.executeQuery();
    //         while (rs.next()) {
    //             Product p = new Product();
    //             p.setName(rs.getString("name"));
    //             p.setType(rs.getString("type"));
    //             p.setPlace(rs.getString("place"));
    //             p.setWarranty(rs.getInt("warranty"));
    //             products.add(p);
    //         }
    //     } catch (Exception e) {
    //         e.printStackTrace();
    //     }

    //     return products;
    // }
// }
