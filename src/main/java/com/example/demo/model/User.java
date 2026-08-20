package com.example.demo.model;

/**
 * Represents a User in our application.
 * Jackson uses the getters in this class to convert the object into JSON.
 */
public class User {

    private Long id;
    private String name;
    private String email;

    // Default constructor (required by many serialization frameworks)
    public User() {
    }

    // Parameterized constructor to easily instantiate User objects
    public User(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    // Getters and Setters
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
}
