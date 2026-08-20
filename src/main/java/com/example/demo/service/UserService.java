package com.example.demo.service;

import com.example.demo.model.User;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * Service layer responsible for business logic and user retrieval.
 * Annotated with @Service so Spring manages it as a Spring Bean (Dependency Injection).
 */
@Service
public class UserService {

    // In-memory sample data store (no database needed for initial learning)
    private final Map<Long, User> userDatabase = new HashMap<>();

    public UserService() {
        // Pre-populate sample users
        userDatabase.put(1L, new User(1L, "John", "john@gmail.com"));
        userDatabase.put(2L, new User(2L, "Jane", "jane@example.com"));
    }

    /**
     * Retrieve a user by their unique ID.
     *
     * @param id the user ID
     * @return the User object if found, or null
     */
    public User getUserById(Long id) {
        return userDatabase.get(id);
    }
}
