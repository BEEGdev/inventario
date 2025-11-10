package com.example.inventario.service;

import com.example.inventario.entity.Product;
import com.example.inventario.exception.HttpException;
import com.example.inventario.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new HttpException(
                        "Producto con ID " + id + " no encontrado",
                        HttpStatus.NOT_FOUND
                ));
    }

    public Product saveProduct(Product product) {
        if (product.getNombre() == null || product.getNombre().trim().isEmpty()) {
            throw new HttpException("El nombre no puede estar vacío", HttpStatus.BAD_REQUEST);
        }
        
        if (product.getPrecio() == null || product.getPrecio() <= 0) {
            throw new HttpException("El precio debe ser mayor que cero", HttpStatus.BAD_REQUEST);
        }
        
        if (product.getCantidad() == null || product.getCantidad() < 0) {
            throw new HttpException("La cantidad no puede ser negativa", HttpStatus.BAD_REQUEST);
        }
        
        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new HttpException("Producto con ID " + id + " no encontrado", HttpStatus.NOT_FOUND);
        }
        productRepository.deleteById(id);
    }
}