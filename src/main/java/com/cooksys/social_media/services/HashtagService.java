package com.cooksys.social_media.services;

import java.util.List;

import com.cooksys.social_media.model.HashtagDto;

public interface HashtagService {
    List<HashtagDto> getAllHashtags();
    HashtagDto getHashtagByLabel(String label);
    boolean validateHashtag(String label);
}
