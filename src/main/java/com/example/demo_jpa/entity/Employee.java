package com.example.demo_jpa.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "empKaTable")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    // Default constructor
    public Employee() {
    }

    // Constructor with parameters
    public Employee(String name) {
        this.name = name;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}