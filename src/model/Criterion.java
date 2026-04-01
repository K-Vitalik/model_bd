package model;

public class Criterion {

    private int id;
    private String name;
    private String type;
    private double weight;
    private String description;

    public Criterion(int id, String name, String type, double weight, String description) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.weight = weight;
        this.description = description;
    }

    public Criterion(String name, String type, double weight, String description) {
        this.name = name;
        this.type = type;
        this.weight = weight;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public double getWeight() {
        return weight;
    }

    public String getDescription() {
        return description;
    }
}