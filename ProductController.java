package com.example.simpleWebApp.Controller;

import com.example.simpleWebApp.model.Product;
import com.example.simpleWebApp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.util.List;

@RestController
public class ProductController {

@Autowired
    ProductService service;

    @GetMapping("/products")
    public List<Product> getProducts(){

        return service.getProducts();
    }
    @GetMapping("/products/{prodId}")
    public Product getProducts(@PathVariable int prodId){

        return service.getProductById(prodId);
    }
    @PostMapping("products")

    public void addProduct(@RequestBody Product prod){

        System.out.println(prod);
        service.addProduct(prod);

    }
    @PutMapping("/products")
    public void updateProduct(@RequestBody Product prod){
        service.updateProduct(prod);
    }
    @DeleteMapping("/products/{prodId}")
    public void deleteProduct(@PathVariable("prodId")  int prodId){
        service.deleteProduct(prodId);
}

}