package ru.hogwarts.school.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.Collection;
import java.util.List;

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

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStudents(Collection<Student> students) {
        this.students = students;
    }
}
