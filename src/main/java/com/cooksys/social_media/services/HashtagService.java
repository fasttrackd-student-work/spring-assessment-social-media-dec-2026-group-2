package com.cooksys.social_media.services;

import java.util.List;

import com.cooksys.social_media.model.HashtagDto;
import com.cooksys.social_media.model.TweetResponseDto;

public interface HashtagService {
    List<HashtagDto> getAllHashtags();
    List<TweetResponseDto> getHashtagByLabel(String label);
}
