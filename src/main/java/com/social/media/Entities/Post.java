package com.social.media.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name ="Post")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int postID;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnore  //THIS IS TO SOLVE THE PROBLEM OF CIRCULAR REFERENCE
    private User user;
}
