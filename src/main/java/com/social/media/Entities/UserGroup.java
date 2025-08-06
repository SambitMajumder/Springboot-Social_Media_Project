package com.social.media.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "user_Group")
public class UserGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int groupID;

    //Owner of the relation that's why used mappedBy
    @ManyToMany(mappedBy = "UserGroups")
    @JsonIgnore
    private Set<User> users = new HashSet<>();

    @Override
    public int hashCode(){
        return Objects.hash(groupID);
    }
}
