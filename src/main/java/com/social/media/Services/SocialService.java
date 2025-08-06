package com.social.media.Services;

import com.social.media.Entities.Profile;
import com.social.media.Entities.User;
import com.social.media.Repositories.ProfileRepository;
import com.social.media.Repositories.UserRepository;
import jakarta.validation.constraints.Null;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SocialService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProfileRepository profileRepository;

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public User saveUser(User userInput) {
        return userRepository.save(userInput);
    }

    public User createUser(User userInput) {
        //Set the User as new otherwise it will give StaleObjectStateException
        userInput.setUserID(0);

        //Getting the profile
        Profile profile = userInput.getProfile();
        if(profile!=null){
            //Make sure the profile is new
            profile.setProfileID(0);
            //maintain the bidirectional relationship
            profile.setUser(userInput);
            userInput.setProfile(profile);
        }
        return userRepository.save(userInput);
    }

    public void deletingUser(int id){
        User expectedUser = userRepository.findById(id).orElseThrow(()->new RuntimeException("User not found"));
        userRepository.delete(expectedUser);
    }
}


