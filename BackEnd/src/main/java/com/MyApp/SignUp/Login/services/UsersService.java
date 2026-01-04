package com.MyApp.SignUp.Login.services;

import com.MyApp.SignUp.Login.model.Users;
import com.MyApp.SignUp.Login.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsersService {
    @Autowired
    private UserRepo repo;

    BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder(12);

    public Users register(Users user){
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        return repo.save(user);
    }

    public boolean login(Users user) {
        Users dbUser = repo.findByUsername(user.getUsername());

        if (dbUser == null) {
            return false; // user not found
        }

        // 2️⃣ Compare raw password with encrypted password
        System.out.println(bCryptPasswordEncoder.matches(user.getPassword(), dbUser.getPassword()));
        return bCryptPasswordEncoder.matches(user.getPassword(), dbUser.getPassword());
    }
}
