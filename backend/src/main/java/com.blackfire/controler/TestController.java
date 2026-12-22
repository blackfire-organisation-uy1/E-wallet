package com.blackfire.controler;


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
        admin.setName("admin");
        admin =adminRepository.save(admin);
        Users user = new Users("gael","boomides@gamil.com","labalelals",647454855,admin);
        userRepository.save(user);
        return "utilisateur savegarder et id:"+user.getId()+ "avecv son admin :"+admin.getName();
    }
}
