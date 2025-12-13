package com.example.inventario.service;

import com.example.inventario.entity.Product;
import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private ArrayList<Product> products = new ArrayList<>();

    // validador
    private void validateProduct(Product product) {
        if (product == null)
            throw new IllegalArgumentException("Producto no puede ser nulo");
        if (product.getPrice() == null || product.getPrice() < 0)
            throw new IllegalArgumentException("El precio no puede ser nulo o negativo");
        if (product.getQuantity() == null || product.getQuantity() < 0)
            throw new IllegalArgumentException("La cantidad no puede ser nula o negativa");
        if (product.getName() == null || product.getName().isEmpty())
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacío");
    }

    // GET
    public List<Product> getProducts() {
        return products;
    }

    public Product getProductByName(String name) {
        for (Product p : products) {
            if (p.getName().equals(name)) {
                return p;
            }
        }
        return null;
    }

    // ADD
    public Product addProduct(Product product) {
        validateProduct(product);
        products.add(product);
        return product;
    }

    // UPDATE
    public Product updateProduct(String name, Product updatedProduct) {
        validateProduct(updatedProduct);
        if (name == null || name.isEmpty())
            throw new IllegalArgumentException("El nombre no puede ser nulo");

        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getName().equals(name)) {
                products.set(i, updatedProduct);
                return updatedProduct;
            }
        }
        return null;
    }

    // DELETE
    public Boolean deleteProduct(Long id) {
        if (id == null) throw new IllegalArgumentException("El id no puede ser nulo");
        
        return products.removeIf(p -> p.getId().equals(id));
    }
}