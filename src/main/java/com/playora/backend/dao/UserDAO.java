package com.playora.backend.dao;

import com.playora.backend.entity.User;

public interface UserDAO {
    public User getUserById(Long id);

    public void saveUser(User user);
}
