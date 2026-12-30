package com.cooksys.social_media.repositories;

import java.util.Collection;
import java.util.List;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cooksys.social_media.entities.Tweet;
import com.cooksys.social_media.entities.User;
import com.cooksys.social_media.model.TweetResponseDto;

@Repository
public interface TweetRepository extends JpaRepository<Tweet, Long> {

    List<Tweet> findByAuthorInAndDeletedFalseOrderByPostedDesc(Collection<User> authors);

    List<Tweet> findAllByAuthorAndDeletedFalseOrderByPostedDesc(User author);

    List<Tweet> findAllByMentionsContainingAndDeletedFalseOrderByPostedDesc(User author);
    
    List<Tweet> findAllByRepostOfNotNull();
    
    
    List<Tweet> findAllByInReplyToId(Long id);

    Optional<Tweet> findByIdAndDeletedFalse(Long id);
    
    List<Tweet> findAllByDeletedFalseOrderByPostedDesc();

}
