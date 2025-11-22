package com.med.footballassistant.service;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.med.footballassistant.model.User;

public interface UserService extends UserDetailsService {
    User saveUser(User user);
}
