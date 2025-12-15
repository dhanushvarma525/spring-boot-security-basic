package com.security.RoleApplication.Service;

import com.security.RoleApplication.Entity.User;
import com.security.RoleApplication.Repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements  UserService{

    @Autowired
   private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Override
    public User registerUser(User user ) {

        if(userRepo.findByUserName(user.getUserName()) != null) {
            throw new RuntimeException("User Already Exist...");
        } else {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            return userRepo.save(user);
        }

    }

    @Override
    public String loginUser(User user) {

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(user.getUserName(), user.getPassword())
            );
            return "Login Successful";
        } catch (BadCredentialsException e) {
            return "Invalid UserName or Password";
        } catch(Exception e) {
            return "Login Failed..";
        }
    }
}
