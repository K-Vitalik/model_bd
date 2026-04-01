package model;

public class Alternative {

    private int id;
    private String name;
    private String description;

    public Alternative(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public Alternative(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}