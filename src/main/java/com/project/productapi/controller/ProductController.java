package com.project.productapi.controller;

import com.project.productapi.entity.Product;
import com.project.productapi.service.ProductService;
import jakarta.persistence.EnumType;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    ProductService prodService;

    @GetMapping("/test")
    public ResponseEntity<String> test(){
        return ResponseEntity.ok("correct");
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProduct(@Valid @RequestBody Product product){
        Product added = prodService.addProduct(product);
        return ResponseEntity.status(201).body(added);
    }

    @GetMapping("/all-products")
    public ResponseEntity<List<Product>> getProducts(){
        return ResponseEntity.ok(prodService.getAllProducts());
    }

    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<Product> getAProduct(@PathVariable Long id){
        return ResponseEntity.ok(prodService.getTheProduct(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product updateProduct){
        return ResponseEntity.ok(prodService.updateProduct(id, updateProduct));

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id){
        prodService.deleteTheProduct(id);
        return ResponseEntity.ok("deleted...");
    }

}
