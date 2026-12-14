package com.pluralsight.northwindapi.controller;

import com.pluralsight.northwindapi.model.Product;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final List<Product> products = new ArrayList<>();

    public ProductController() {
        products.add(new Product(1, "PAN CORN FLOUR", new BigDecimal("4.50")));
        products.add(new Product(2, "DORITOS", new BigDecimal("3.75")));
        products.add(new Product(3, "OREOS", new BigDecimal("6.50")));
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return products;
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable int id) {
        for (Product product : products) {
            if (product.getProductId() == id) {
                return product;
            }
        }
        return null;
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        product.setProductId(products.size() + 1);
        products.add(product);
        return product;
    }
}
