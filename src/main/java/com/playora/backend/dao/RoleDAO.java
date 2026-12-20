package com.playora.backend.dao;

import com.playora.backend.entity.Role;

public interface RoleDAO {
    Role getRoleByName(String roleName);

}
