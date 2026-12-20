package com.playora.backend.service;

import com.playora.backend.dao.RoleDAO;
import com.playora.backend.dao.UserDAO;
import com.playora.backend.entity.Role;
import com.playora.backend.entity.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class UserServiceImpl implements UserService{


    private final UserDAO userDAO;
    private final RoleDAO roleDAO;
    private final PasswordEncoder passwordEncoder;


    public UserServiceImpl(UserDAO userDAO, RoleDAO roleDAO, PasswordEncoder passwordEncoder) {
        this.userDAO = userDAO;
        this.roleDAO = roleDAO;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    @Transactional
    public void registerUser(String name, String email, String roleName, String password, String phone) {


        if(userDAO.findByEmail(email)!=null){
            throw new IllegalArgumentException("Email already registered");
        }

        Role role= roleDAO.getRoleByName(roleName);

        if(role==null){
            throw new IllegalArgumentException("Invalid role");

        }

        String hashedPassword = passwordEncoder.encode(password);

        User user= new User(name, hashedPassword,  email,
                 phone,  role);

        userDAO.saveUser(user);

    }

    @Override
    public User getUserById(Long id) {
        return null;
    }
}
