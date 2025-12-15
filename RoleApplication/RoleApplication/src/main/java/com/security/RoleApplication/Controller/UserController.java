package com.security.RoleApplication.Controller;

import com.security.RoleApplication.Entity.User;
import com.security.RoleApplication.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {

    @Autowired
    private UserService userService;


    @PostMapping("/signup")
    public ResponseEntity<User> createUser(@RequestBody User user
                                          )
    {
        User savedUser = userService.registerUser(user);
        return  new ResponseEntity<>(savedUser , HttpStatus.CREATED);
    }

    @PostMapping("/user/login")
    public ResponseEntity<String> loginUser( @RequestBody User user)
    {
        userService.loginUser(user);
        return  new ResponseEntity<>("Logged in Sucessfully.." , HttpStatus.OK);

    }

}
