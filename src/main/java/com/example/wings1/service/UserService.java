package com.example.wings1.service;

import com.example.wings1.model.UserModel;
import com.example.wings1.repository.RoleRepository;
import com.example.wings1.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;

    public UserModel getUserByEmail(String email){
        return userRepository.findByEmail(email).orElse(null);
    }
}
