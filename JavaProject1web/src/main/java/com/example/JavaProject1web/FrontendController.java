package com.example.JavaProject1web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class FrontendController {

    @Autowired
    ProductService service;

    @GetMapping({"/", "/products"})
    public String listProducts(Model model) {
        model.addAttribute("products", service.getAllProducts());
        return "index";
    }

    @GetMapping("/products/search")
    public String searchProducts(@RequestParam("searchBy") String searchBy, @RequestParam("query") String query, Model model) {
        List<Product> results;
        try {
            switch (searchBy.toLowerCase()) {
                case "name":
                    results = service.getProduct(query);
                    break;
                case "place":
                    results = service.getProductsByPlace(query);
                    break;
                case "type":
                    results = service.getProductsByType(query);
                    break;
                case "warranty":
                    results = service.getProductsByWarranty(Integer.parseInt(query));
                    break;
                default:
                    results = service.getAllProducts();
            }
        } catch (Exception e) {
            results = service.getAllProducts(); // fallback on error e.g. parsing integer
            model.addAttribute("error", "Invalid search query.");
        }
        
        model.addAttribute("products", results);
        return "index";
    }

    @GetMapping("/product/add")
    public String showAddForm() {
        return "add-product";
    }

    @PostMapping("/product/add")
    public String addProduct(@RequestParam("name") String name,
                             @RequestParam("type") String type,
                             @RequestParam("place") String place,
                             @RequestParam("warranty") int warranty) {
        Product p = new Product(name, type, place, warranty);
        service.addProduct(p);
        return "redirect:/";
    }

    @GetMapping("/product/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        Product product = service.getProductById(id);
        if (product != null) {
            model.addAttribute("product", product);
            return "edit-product";
        }
        return "redirect:/";
    }

    @PostMapping("/product/edit")
    public String updateProduct(@RequestParam("id") int id, @RequestParam("place") String place) {
        service.updateProductPlace(id, place);
        return "redirect:/";
    }

    @GetMapping("/product/delete/{id}")
    public String deleteProduct(@PathVariable("id") int id) {
        service.deleteProduct(id);
        return "redirect:/";
    }
}
