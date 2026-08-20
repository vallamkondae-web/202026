package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
     * Handles HTTP GET requests to /api/users/{id}
     * Example: GET http://localhost:8081/api/users/1
     *
     * @param id the user ID extracted from the URL path
     * @return 200 OK with User JSON if found, or 404 NOT FOUND if not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }
}
