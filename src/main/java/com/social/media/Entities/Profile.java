package com.social.media.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Profile")
@Entity
public class Profile {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int profileID;

    //This is the owner entity
    @OneToOne
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;

    private String description;

    public void setUser(User user) {
        this.user = user;

        if (user != null && user.getProfile() != this) {
            user.setProfile(this);
        }
    }
}
