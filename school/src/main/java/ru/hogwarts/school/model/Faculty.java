package ru.hogwarts.school.model;

public class Faculty {

    private long id;
    private String name;
    private String colour;

    public Faculty(String name, long id, String colour) {
        this.name = name;
        this.id = id;
        this.colour = colour;
    }

    public String getColour() {
        return colour;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
}
