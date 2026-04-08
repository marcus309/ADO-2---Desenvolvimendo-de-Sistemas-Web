package br.com.carstore.carstore;

import jakarta.validation.constraints.NotBlank;

public class Car {
    private Long id;

    @NotBlank(message = "O modelo é obrigatório")
    private String model;

    @NotBlank(message = "A marca é obrigatória")
    private String brand;

    public Car() {}

    public Car(Long id, String model, String brand) {
        this.id = id;
        this.model = model;
        this.brand = brand;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
}