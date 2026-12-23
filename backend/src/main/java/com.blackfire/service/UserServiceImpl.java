package com.blackfire.service;

import com.blackfire.model.Users;
import com.blackfire.repository.UserRepository;

import java.util.List;
import java.util.Optional;

public class UserServiceImpl implements UserService {

    private  final UserRepository userRepo;

    public UserServiceImpl(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public Users findById(long id) {
        return userRepo.findById(id).orElse(null);
    }

    @Override
    public List<Users> searchByEmail(String email) {
        return userRepo.findByEmailContainingIgnoreCase(email);
    }


    @Override
    public List<Users> findByNameContainingIgnoreCase(String name) {
        return userRepo.findByNameContainingIgnoreCase(name);
    }

    @Override
    public Users create(Users users) {
        return userRepo.save(users);
    }

    @Override
    public Users update(long id, Users users) {
        users.setId(id);
        return userRepo.save(users);
    }

    @Override
    public void delete(long id) {

    }


    @Override
    public List<Users> searchByName(String name) {
        return userRepo.findByNameContainingIgnoreCase(name);
    }

    @Override
    public Optional<Users> findByEmail(String email) {
        return userRepo.findByEmail(email);
    }

    @Override
    public List<Users> findByEmailContainingIgnoreCase(String email) {
        return userRepo.findByEmailContainingIgnoreCase(email);
    }
}
