package com.cooksys.social_media.repositories;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cooksys.social_media.entities.Tweet;
import com.cooksys.social_media.entities.User;

@Repository
public interface TweetRepository extends JpaRepository<Tweet, Long> {

    List<Tweet> findByAuthorInAndDeletedFalseOrderByPostedDesc(Collection<User> authors);

    List<Tweet> findAllByAuthorAndDeletedFalseOrderByPostedDesc(User author);

    List<Tweet> findAllByMentionsContainingAndDeletedFalseOrderByPostedDesc(User author);
    
}
