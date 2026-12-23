package com.cooksys.social-media.entities;

import java.util.List;
import java.util.ArrayList;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistance.JoinColumn;
import jakarta.persistence.Column;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.sql.Varchar;


@Entity
@NoArgsConstructor
@Getter
@Setter
public class Tweet {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;
  
  @ManyToOne
  @JoinColumn
  @Column(nullable = false)
  private integer author;

  @Column(nullable = false)
  private Timestamp posted;

  private boolean deleted = false;

  // Can be null
  private Varchar content;

  // Can be null
  @ManyToOne
  @JoinColumn
  private integer inReplyTo;

  // Can be null
  @ManyToOne
  @JoinColumn
  private integer repostOf;

  @ManyToMany(mappedBy = "tweets")
  private List<Hashtag> Hashtags = new ArrayList<>();

  @OneToMany(mappedBy = "likedTweets")
  private List<like> likes = new ArrayList<>();

  @OneToMany(mappedBy = "mentions")
  private List<Mention> mentions = new ArrayList();
}
