package com.example.demo.Controller;

import com.example.demo.Entity.UserRecord;
import com.example.demo.Repository.UserRepository;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // CREATE USER
    @PostMapping
    public ResponseEntity<UserRecord> createUser(@RequestBody UserRecord user) {
        return new ResponseEntity<>(userRepository.save(user), HttpStatus.CREATED);
    }

    // GET USER BY ID
    @GetMapping("/{id}")
    public ResponseEntity<UserRecord> getUser(@PathVariable int id) {
        return userRepository.findById(id)
                .map(user -> new ResponseEntity<>(user, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // GET ALL USERS
    @GetMapping
    public ResponseEntity<List<UserRecord>> getAllUsers() {
        return new ResponseEntity<>(userRepository.findAll(), HttpStatus.OK);
    }

    // UPDATE USER
    @PutMapping("/{id}")
    public ResponseEntity<UserRecord> updateUser(
            @PathVariable int id,
            @RequestBody UserRecord updatedUser) {

        return userRepository.findById(id).map(user -> {
            user.setUserName(updatedUser.getUserName());
            user.setAddress(updatedUser.getAddress());
            user.setPhoneNo(updatedUser.getPhoneNo());
            user.setPassword(updatedUser.getPassword());
            return new ResponseEntity<>(userRepository.save(user), HttpStatus.OK);
        }).orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // DELETE USER
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return new ResponseEntity<>("User deleted successfully", HttpStatus.OK);
        }
        return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
    }
}





