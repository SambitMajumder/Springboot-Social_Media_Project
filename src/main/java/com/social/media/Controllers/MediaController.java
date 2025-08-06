package com.social.media.Controllers;

import com.social.media.Entities.User;
import com.social.media.Services.SocialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MediaController {

    @Autowired
    private SocialService socialService;

    @GetMapping("/social/users")
    public ResponseEntity<List<User>> getUsers(){
        return new ResponseEntity<>(socialService.getUsers(), HttpStatus.OK);
    }

    @PostMapping("/social/users")
    public ResponseEntity<User> createUser(@RequestBody User user){
        return new ResponseEntity<>(socialService.createUser(user), HttpStatus.CREATED);
    }

    @DeleteMapping("/social/users/{userId}")
    public ResponseEntity<String> deleteUser(@PathVariable int userId){
        socialService.deletingUser(userId);
        return new ResponseEntity<>("Deleted Successfully", HttpStatus.OK);
    }

}
