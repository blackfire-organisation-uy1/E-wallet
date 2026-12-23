package com.blackfire.service;

import com.blackfire.model.Admin;
import com.blackfire.model.Users;

import java.util.Optional;


public interface AdminService {
    Admin createAdmin(Admin admin);
    Admin updateAdmin(Admin admin);
    Admin findAdminByUsername(String username);
    Users findUserByAdmin(Admin admin);
    void deleteAdmin(Admin admin);
    void deleteById(Admin admin);
    Optional<Users> findUserById(Admin admin);
}
