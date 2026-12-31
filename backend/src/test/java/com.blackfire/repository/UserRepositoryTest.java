package com.blackfire.repository;

import com.blackfire.model.Users;
import com.blackfire.model.Admin;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testFindByEmail() {

        // Création d'un administrateur
        Admin admin = new Admin();

        // Création d'un utilisateur
        Users user = new Users(
                "Johnny",
                "pj2035215@gmail.com",
                "password123",
                670000000,
                admin
        );

        // Enregistrement
        userRepository.save(user);

        // Recherche par email
        Users foundUser = userRepository
                .findByEmail("pj2035215@gmail.com")
                .orElse(null);

        // Vérification
        assertNotNull(foundUser);
        assertEquals("Johnny", foundUser.getName());
        assertEquals("pj2035215@gmail.com", foundUser.getEmail());
    }
}