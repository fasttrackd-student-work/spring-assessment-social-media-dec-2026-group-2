package com.cooksys.social_media.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cooksys.social_media.entities.Hashtag;

public interface HashtagRepository extends JpaRepository<Hashtag, Long> {

}
