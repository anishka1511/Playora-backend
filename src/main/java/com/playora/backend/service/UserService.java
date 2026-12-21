package com.playora.backend.service;

import com.playora.backend.entity.User;

public interface UserService {
     void registerUser(String name, String email, String roleName, String password, String phone);

     User getUserById(Long id);

     User authenticateUser(String email, String password);
}
