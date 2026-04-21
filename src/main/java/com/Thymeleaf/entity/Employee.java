package com.Thymeleaf.entity;

import jakarta.persistence.*;

@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;   // ✅ FIXED

    private String name;
    private String email;
    private String address;
    private String position;
    private double salary;

    // ✅ Default Constructor (MANDATORY)
    public Employee() {
    }

    // ✅ Parameterized Constructor (optional)
    public Employee(Long id, String name, String email, String address, String position, double salary) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.address = address;
        this.position = position;
        this.salary = salary;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", email=" + email +
               ", address=" + address + ", position=" + position + ", salary=" + salary + "]";
    }
}