package com.blackfire.controler;


import com.blackfire.model.Users;
import com.blackfire.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    private final UserRepository userRepository;
    public TestController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/api/test")
    public String testDatabase(){
        Users users = new Users("gael","boomides@gamil.com","labalelals",647454855);
        userRepository.save(users);
        return "utilisateur savegarder et id:"+users.getId();
    }
}
