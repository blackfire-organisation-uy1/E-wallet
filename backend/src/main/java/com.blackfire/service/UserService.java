package com.blackfire.service;

import com.blackfire.model.Users;

import java.util.List;
import java.util.Optional;

public interface UserService
{
    Users findById(long id);
    Users create(Users users);
    Users update(long id,Users users);
    void delete(long id);
    List<Users> searchByEmail(String email);
    List<Users> searchByName(String name);
    Optional<Users> findByEmail(String email);

    List<Users> findByEmailContainingIgnoreCase(String email);

    List<Users> findByNameContainingIgnoreCase(String name);


}
