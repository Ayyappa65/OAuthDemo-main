package com.ayyappa.OAuthDemo.service;

import java.util.HashSet;
import java.util.Set;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final Set<String> existingUsers = new HashSet<>();

    public boolean isExistingUser(String email) {
        return existingUsers.contains(email);
    }
    
    public void addUser(String email) {
        existingUsers.add(email);
    }
}