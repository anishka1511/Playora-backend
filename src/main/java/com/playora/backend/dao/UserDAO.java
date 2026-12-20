package com.playora.backend.dao;

import com.playora.backend.entity.User;

import java.util.List;

public interface UserDAO {
    public User getUserById(Long id);

    public List<User> findByEmail(String email);

    public void saveUser(User user);
}
