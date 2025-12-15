package com.security.RoleApplication.Service;

import com.security.RoleApplication.Entity.User;

public interface UserService {

    public User registerUser(User user);

    public String loginUser(User user);
}
