package com.security.RoleApplication.Repo;

import com.security.RoleApplication.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {

    User findByUserName(String userName);
}
