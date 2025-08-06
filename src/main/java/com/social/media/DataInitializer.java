package com.social.media;

import com.social.media.Entities.Post;
import com.social.media.Entities.Profile;
import com.social.media.Entities.User;
import com.social.media.Entities.UserGroup;
import com.social.media.Repositories.PostRepository;
import com.social.media.Repositories.ProfileRepository;
import com.social.media.Repositories.UserGroupRepository;
import com.social.media.Repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final PostRepository postRepository;
    private final UserGroupRepository userGroupRepository;

    public DataInitializer(UserRepository userRepository, ProfileRepository profileRepository, PostRepository postRepository, UserGroupRepository userGroupRepository) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
        this.postRepository = postRepository;
        this.userGroupRepository = userGroupRepository;
    }

    //THIS BEAN IS USED WHEN THE APPLICATION IS LOADED
    //IT WILL CREATE THE NECESSARY DATA
    @Bean
    public CommandLineRunner initializeData(){
        return args -> {
            //CREATE USERS
            User user1 = new User();
            User user2 = new User();
            User user3 = new User();

            //SAVE USERS TO THE DATABASE
            userRepository.save(user1);
            userRepository.save(user2);
            userRepository.save(user3);

            //CREATE USER GROUPS
            UserGroup group1 = new UserGroup();
            UserGroup group2 = new UserGroup();

            //ADD THE USERS TO THE GROUP
            group1.getUsers().add(user1);
            group1.getUsers().add(user2);
            group2.getUsers().add(user2);
            group2.getUsers().add(user3);

            //ADD THE GROUPS TO THE DATABASE
            userGroupRepository.save(group1);
            userGroupRepository.save(group2);

            //ADD GROUPS WITH USERS
            user1.getUserGroups().add(group1);
            user2.getUserGroups().add(group1);
            user2.getUserGroups().add(group2);
            user3.getUserGroups().add(group2);

            //AFTER MAPPING SAVE THE USERS IN THE DATABASE
            userRepository.save(user1);
            userRepository.save(user2);
            userRepository.save(user3);

            //CREATE POSTS
            Post post1 = new Post();
            Post post2 = new Post();
            Post post3 = new Post();

            //CONNECT POSTS WITH THE USER
            post1.setUser(user1);
            post2.setUser(user2);
            post3.setUser(user3);

            //SAVE POSTS TO THE DATABASE
            postRepository.save(post1);
            postRepository.save(post2);
            postRepository.save(post3);

            //CREATE PROFILES
            Profile profile1 = new Profile();
            Profile profile2 = new Profile();
            Profile profile3 = new Profile();

            //CONNECT PROFILE WITH THE USERS
            profile1.setUser(user1);
            profile2.setUser(user2);
            profile3.setUser(user3);

            //SAVE THE PROFILES TO THE DATABASE
            profileRepository.save(profile1);
            profileRepository.save(profile2);
            profileRepository.save(profile3);
        };
    }
}









