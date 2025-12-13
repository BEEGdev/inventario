package com.example.inventario.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.inventario.service.ProductService;
import com.example.inventario.entity.ProductEntity;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<List<ProductEntity>> getProducts() {
        List<ProductEntity> products = productService.getProducts();
        return ResponseEntity.ok(products);
    }

    // GET BY NAME
    @GetMapping("/{name}")
    public ResponseEntity<ProductEntity> getProductByName(@PathVariable String name) {
        ProductEntity product = productService.getProductByName(name);

        if (product != null) {
            return ResponseEntity.ok(product);
        }
        return ResponseEntity.notFound().build();
    }
    
    // ADD
    @PostMapping
    public ResponseEntity<ProductEntity> addProduct(@RequestBody ProductEntity product){
        ProductEntity addedProduct = productService.addProduct(product);
        return ResponseEntity.ok(addedProduct);
    }

    // UPDATE
    @PutMapping("/{name}")
    public ResponseEntity<ProductEntity> updateProduct(
            @PathVariable String name, 
            @RequestBody ProductEntity updatedProduct){

        ProductEntity product = productService.updateProduct(name, updatedProduct);

        if (product != null) {
            return ResponseEntity.ok(product);
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id){

        Boolean deleted = productService.deleteProduct(id);
        
        if (Boolean.TRUE.equals(deleted)) {
            return ResponseEntity.ok().build();
        }

        return ResponseEntity.notFound().build();
    }
}
