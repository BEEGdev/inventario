package com.example.inventario.service;

import com.example.inventario.entity.ProductEntity;
import com.example.inventario.repository.ProductRepository;
import com.example.inventario.exception.ProductNotFoundException;
import com.example.inventario.exception.InvalidProductException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
    
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    //validador
    private void validateProduct(ProductEntity product) {
        if (product == null)
            throw new InvalidProductException("Producto no puede ser nulo");
        if (product.getPrice() == null)
            throw new InvalidProductException("El precio no puede ser nulo");
        if (product.getPrice() < 0)
            throw new InvalidProductException("El precio no puede ser negativo");
        if (product.getQuantity() == null)
            throw new InvalidProductException("La cantidad no puede ser nula");
        if (product.getQuantity() < 0)
            throw new InvalidProductException("La cantidad no puede ser negativa");
        if (product.getName() == null || product.getName().isEmpty())
            throw new InvalidProductException("El nombre no puede ser nulo o vacío");
    }

    //GET
    public List<ProductEntity> getProducts() {
        return productRepository.findAll();
    }

    public ProductEntity getProductByName(String name) {
        if (name == null || name.isEmpty())
            throw new InvalidProductException("El nombre no puede ser nulo o vacío");
        
        return productRepository.findByName(name)
            .orElseThrow(() -> new ProductNotFoundException("Producto no encontrado: " + name));
    }

    //ADD
    public ProductEntity addProduct(ProductEntity product) {
        validateProduct(product);
        return productRepository.save(product);
    }

    //UPDATE
    public ProductEntity updateProduct(String name, ProductEntity updatedProduct) {
        if (name == null || name.isEmpty())
            throw new InvalidProductException("El nombre no puede ser nulo o vacío");
        
        validateProduct(updatedProduct);

        return productRepository.findByName(name)
            .map(product -> {
                product.setName(updatedProduct.getName());
                product.setPrice(updatedProduct.getPrice());
                product.setQuantity(updatedProduct.getQuantity());
                return productRepository.save(product);
            })
            .orElseThrow(() -> new ProductNotFoundException("Producto no encontrado: " + name));
    }

    //DELETE
    public Boolean deleteProduct(Long id) {
        if (id == null) 
            throw new InvalidProductException("El id no puede ser nulo");
        
        if (!productRepository.existsById(id)) {
            throw new ProductNotFoundException("Producto no encontrado con id: " + id);
        }
        
        productRepository.deleteById(id);
        return true;
    }
}