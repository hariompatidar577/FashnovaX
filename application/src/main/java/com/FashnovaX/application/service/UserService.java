package com.FashnovaX.application.service;

import com.FashnovaX.application.dto.LoginRequest;
import com.FashnovaX.application.entity.User;
import com.FashnovaX.application.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User registeruser(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("User with email " + user.getEmail() + " already exists");
        }
        //pehle se hi by default role customer set kr do
        user.setRole("CUSTOMER");
        // agr new aaya he email to database me save kr do
        return userRepository.save(user);
    }


    public User loginUser(String email, String password) {

        //cheak krenge ki email pehle se he ya nhi
        return userRepository.findByEmail(email)
                .map(user -> {
                    // mail mil gya he to password matchkro
                    if (user.getPassword().equals(password)) {

                        return user;
                    }
                    else {
                        throw new RuntimeException("Invalid email or password");
                    }
                })
                //nhi mila emil to
                .orElseThrow(() -> new RuntimeException("User not found"));

    }


}