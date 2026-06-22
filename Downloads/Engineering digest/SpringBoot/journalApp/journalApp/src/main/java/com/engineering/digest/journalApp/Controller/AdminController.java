package com.engineering.digest.journalApp.Controller;


import com.engineering.digest.journalApp.Entity.User;
import com.engineering.digest.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private UserService userService;

    @GetMapping("/all-users")
    public ResponseEntity<?> getAllUsers(){
        // Call it on the instance: userService.getAll()
        List<User> all = userService.getAll();
        if(all!=null && !all.isEmpty()){
            return new ResponseEntity<>(all, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("/create-admin-user")
    public ResponseEntity<String> createUser(@RequestBody User user){
        userService.saveAdmin(user);
        return new ResponseEntity<>("Admin user created successfully", HttpStatus.CREATED);
    }
}