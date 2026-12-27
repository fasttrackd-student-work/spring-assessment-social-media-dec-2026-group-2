package com.cooksys.social_media.entities;

import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Column;
import jakarta.persistence.JoinTable;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

import org.hibernate.annotations.CreationTimestamp;

@Entity
@NoArgsConstructor
@Getter
@Setter
public class Tweet {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  
  @ManyToOne
  @JoinColumn
  private User author;

  @Column(nullable = false)
  @CreationTimestamp
  private Timestamp posted;

  private boolean deleted = false;

  // Can be null
  private String content;

  // Can be null
  @ManyToOne
  @JoinColumn
  private Tweet inReplyTo;

  // Can be null
  @ManyToOne
  @JoinColumn
  private Tweet repostOf;

  @ManyToMany()
  @JoinTable(
    name = "tweet_hashtags",
    joinColumns = @JoinColumn(name = "tweet_id"),
    inverseJoinColumns = @JoinColumn(name = "hashtag_id")
  )

  private Set<Hashtag> hashtags = new HashSet<>();

  @ManyToMany(mappedBy = "likedTweets")
  private List<User> likes = new ArrayList<>();

  @ManyToMany()
  @JoinTable(
    name = "user_mentions",
    joinColumns = @JoinColumn(name = "tweet_id"),
    inverseJoinColumns = @JoinColumn(name = "user_id")
  )
  private List<User> mentions = new ArrayList();

}
