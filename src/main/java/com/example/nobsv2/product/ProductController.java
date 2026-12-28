package com.example.nobsv2.product;

import org.springframework.web.bind.annotation.*;

@RestController
public class ProductController {

    @PostMapping
    public String createProduct(){
        return "Product Created";
    }

    @GetMapping
    public String getProduct(){
        return "Product Retrieved";
    }

    @PutMapping
    public String updateProduct(){
        return "Product updated";
    }

    @DeleteMapping
    public String deleteProduct(){
        return "Product deleted";
    }
}
