package com.MyApp.SignUp.Login.controller;

import com.MyApp.SignUp.Login.model.Users;
import com.MyApp.SignUp.Login.services.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class UsersController {
    @Autowired
    private UsersService usersService;

    @PostMapping("/signup")
    public Users register(@RequestBody Users user){
        return usersService.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody Users users) {
        boolean success = usersService.login(users);

        if (success) {
            return "Login successful";
        } else {
            return "Invalid username or password";
        }
    }

}
