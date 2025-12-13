package com.example.inventario.entity;

public class ElectronicProduct extends Product {
    private String brand;
    private String model;

    public ElectronicProduct(){}

    public ElectronicProduct(String name, Double price,Integer quantity, String brand, String model) {
        super(name, price, quantity);
        this.brand = brand;
        this.model = model;
    }
    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model; 
    }
    @Override
    public String showInfo() { 
        return super.showInfo() + ", Brand: " + brand + ", Model: " + model;
    }
}
