package com.cooksys.social_media.entities;

import java.sql.Timestamp;
import java.util.Set;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Table(name = "user_table")
@Entity
@NoArgsConstructor
@Data
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Embedded
    private Credentials credentials;

    @Embedded
    private Profile profile;

    private boolean deleted = false;

    @CreationTimestamp
    private Timestamp joined;

    //Commenting out the fields that depend on Tweet Entity
    // @OneToMany(mappedBy = "author")
    // @ToString.Exclude
    // private Set<Tweet> tweets;

    // @ManyToMany
    // @JoinTable(
    //     name = "user_likes",
    //     joinColumns = @JoinColumn(name = "user_id"),
    //     inverseJoinColumns = @JoinColumn(name = "tweet_id")
    // )
    // @ToString.Exclude
    // private Set<Tweet> likedTweets;

    // @ManyToMany(mappedBy = "mentionedUsers")
    // private Set<Tweet> mentions;

    @ManyToMany
    @JoinTable(
        name = "followers_following",
        joinColumns = @JoinColumn(name = "follower_id"),
        inverseJoinColumns = @JoinColumn(name = "following_id")
    )
    @ToString.Exclude
    private Set<User> following;
    
    @ManyToMany(mappedBy = "following")
    @ToString.Exclude
    private Set<User> followers;
    
}
