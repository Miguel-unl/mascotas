package unl.edu.ec.miMascotaModel;

import java.util.Objects;

public class Service extends BaseEntity {
    private String name;
    private String description;
    private double price;

    public Service() {}

    // Getters y Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
