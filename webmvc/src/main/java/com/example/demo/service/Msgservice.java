package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.Repository.UserRepository;
import com.example.demo.entity.User;

@Service
public class Msgservice {
    @Autowired
    private UserRepository userrepo;

    public String getWelcomeMsg() {
        return "welcome to pavan kalyan";
    }

    public String getGreetMsg() {
        return "good morning";
    }

    public User getUserByName(String name) {
        return userrepo.findByName(name);
    }
}
