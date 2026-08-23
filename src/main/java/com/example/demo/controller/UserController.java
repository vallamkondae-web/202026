package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller exposing user-related HTTP endpoints.
 * - @RestController marks this as a controller where methods return response data (JSON) directly.
 * - @RequestMapping("/api/users") establishes the base URL prefix for this resource.
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    // Constructor injection: Spring automatically injects the UserService bean
    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * READ (All) - Handles HTTP GET requests to /api/users
     * Example: GET http://localhost:8081/api/users
     */
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    /**
     * READ (One) - Handles HTTP GET requests to /api/users/{id}
     * Example: GET http://localhost:8081/api/users/1
     */
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }

    /**
     * CREATE - Handles HTTP POST requests to /api/users
     * Example: POST http://localhost:8081/api/users with JSON body
     */
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User createdUser = userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
    }

    /**
     * UPDATE - Handles HTTP PUT requests to /api/users/{id}
     * Example: PUT http://localhost:8081/api/users/1 with JSON body
     */
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        try {
            User updatedUser = userService.updateUser(id, user);
            return ResponseEntity.ok(updatedUser);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * DELETE - Handles HTTP DELETE requests to /api/users/{id}
     * Example: DELETE http://localhost:8081/api/users/1
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}

