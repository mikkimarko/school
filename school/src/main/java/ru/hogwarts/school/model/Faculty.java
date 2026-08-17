package ru.hogwarts.school.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.Collection;

@Entity
public class Faculty {
    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private String colour;

    @JsonIgnore
    @OneToMany (mappedBy = ("faculty"))
    private Collection<Student> students;

    public Collection<Student> getStudents(){
        return students;
    }

    public Faculty() {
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
