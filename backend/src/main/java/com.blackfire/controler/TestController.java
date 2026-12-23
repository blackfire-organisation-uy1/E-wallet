package com.blackfire.controler;

import  java.util.Scanner;
import com.blackfire.model.Admin;
import com.blackfire.model.Users;
import com.blackfire.repository.AdminRepository;
import com.blackfire.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    private final UserRepository userRepository;
    private final AdminRepository adminRepository;

    public TestController(UserRepository userRepository, AdminRepository adminRepository) {
        this.userRepository = userRepository;
        this.adminRepository = adminRepository;
    }

    @GetMapping("/api/test")
    public String testDatabase(){
        Admin admin = new Admin();
        admin.setEmail("admin@gmail.com");
        admin.setPassword("admin");
        admin.setName("admin"+System.currentTimeMillis());
        admin =adminRepository.save(admin);
        String mail = "user" + System.currentTimeMillis() + "@gmail.com";
        Users user = new Users("gael",mail,"labalelals",647454855,admin);
        userRepository.save(user);
        return "utilisateur savegarder \n id:"+user.getId()+ " \n  admin :"+admin.getName();
    }
}
