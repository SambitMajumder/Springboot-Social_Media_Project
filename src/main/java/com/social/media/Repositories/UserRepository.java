package com.social.media.Repositories;

import com.social.media.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
    //User findByUserID(int id);
}
