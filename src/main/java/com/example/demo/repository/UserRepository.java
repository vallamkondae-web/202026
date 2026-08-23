package com.example.demo.repository;

import com.example.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for {@link User} entities.
 * Extending {@link JpaRepository} provides standard CRUD operations.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
