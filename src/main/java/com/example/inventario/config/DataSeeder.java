// DataSeeder.java
package com.example.inventario.config;

import com.example.inventario.entity.ProductEntity;
import com.example.inventario.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataSeeder(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Limpiar BD (opcional, si usas create-drop no es necesario)
        productRepository.deleteAll();

        // Crear productos iniciales
        ProductEntity laptop = new ProductEntity();
        laptop.setName("Laptop");
        laptop.setPrice(999.99);
        laptop.setQuantity(10);

        ProductEntity mouse = new ProductEntity();
        mouse.setName("Mouse");
        mouse.setPrice(25.50);
        mouse.setQuantity(50);

        ProductEntity teclado = new ProductEntity();
        teclado.setName("Teclado");
        teclado.setPrice(45.99);
        teclado.setQuantity(30);

        ProductEntity monitor = new ProductEntity();
        monitor.setName("Monitor");
        monitor.setPrice(299.99);
        monitor.setQuantity(15);

        ProductEntity webcam = new ProductEntity();
        webcam.setName("Webcam");
        webcam.setPrice(79.99);
        webcam.setQuantity(25);

        // Guardar en BD
        productRepository.save(laptop);
        productRepository.save(mouse);
        productRepository.save(teclado);
        productRepository.save(monitor);
        productRepository.save(webcam);

        System.out.println("✅ Datos iniciales cargados correctamente");
    }
}