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


        if(!userDAO.findByEmail(email).isEmpty()){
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
        User user = userDAO.getUserById(id);

        if (user == null) {
            throw new IllegalArgumentException("User not found with id: " + id);
        }

        return user;
    }

    @Override
    public User authenticateUser(String email, String password) {
        User user = userDAO.findByEmail(email)
                .stream()
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid email or password"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        return user;
    }
}
