package com.blackfire.repository;

import com.blackfire.model.Admin;
import com.blackfire.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Users, Long> {
    boolean existsByEmail(String email);

    List<Users> findAllByAdmin(Admin admin);

    Optional<Users> findByEmail(String email);

    List<Users> findByEmailContainingIgnoreCase(String email);

    List<Users> findByName(String name);

    List<Users> findByNameContainingIgnoreCase(String name);

}
