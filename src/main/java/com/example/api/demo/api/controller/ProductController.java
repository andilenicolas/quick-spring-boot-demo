package com.example.api.demo.api.controller;

import lombok.AllArgsConstructor;
import com.example.api.demo.api.domain.Product;
import com.example.api.demo.api.repository.ProductRepo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("product")
public class ProductController {

    private final ProductRepo productRepo;

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Product>> getById(@PathVariable Long id){
        return ResponseEntity.ok(productRepo.getById(id));
    }

    @GetMapping("/all")
    public ResponseEntity<Collection<Product>> getAll(){
        return ResponseEntity.ok(productRepo.getAll());
    }

    @PostMapping("add")
    public ResponseEntity<Product> add(@RequestBody Product product){
        return ResponseEntity.ok(productRepo.add(product));
    }

    @PutMapping("update")
    public ResponseEntity<Product> update(@RequestBody Product product){
        return ResponseEntity.ok(productRepo.update(product));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Product> delete(@PathVariable Long id){
        return ResponseEntity.ok(productRepo.deleteById(id));
    }
}
