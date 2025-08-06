package com.social.media.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.engine.spi.CascadeStyle;

import java.util.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "User")
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userID;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Profile profile;

    @OneToMany(mappedBy = "user")
    private List<Post> posts = new ArrayList<>();

    //here we are creating one joined table to tackle the many to many
    @ManyToMany
    @JoinTable(
            name = "user_group_join_table",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "group_id")
    )
    private Set<UserGroup> UserGroups = new HashSet<>();

    @Override
    public int hashCode(){
        return Objects.hash(userID);
    }

    public void setProfile(Profile profile) {
        this.profile = profile;

        if (profile != null && profile.getUser() != this) {
            profile.setUser(this);
        }
    }
}
