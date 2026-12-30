package com.cooksys.social_media.servicesImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.cooksys.social_media.mappers.HashtagMapper;
import com.cooksys.social_media.mappers.TweetMapper;
import com.cooksys.social_media.model.HashtagDto;
import com.cooksys.social_media.model.TweetResponseDto;
import com.cooksys.social_media.repositories.HashtagRepository;
import com.cooksys.social_media.services.HashtagService;
import com.cooksys.social_media.entities.Hashtag;
import com.cooksys.social_media.exceptions.BadRequestException;
import com.cooksys.social_media.exceptions.NotFoundException;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HashtagServiceImpl implements HashtagService{
    private final HashtagRepository hashtagRepository;
    private final HashtagMapper hashtagMapper;
    private final TweetMapper tweetMapper;

    @Override
    public List<HashtagDto> getAllHashtags() {
        return hashtagMapper.entitiesToDtos(hashtagRepository.findAll());
    }

    @Override
    public List<TweetResponseDto> getHashtagByLabel(String label) {
        Hashtag hashtag = hashtagRepository.findByLabel(label).orElseThrow(() 
                        -> new NotFoundException("Label not found"));
        return tweetMapper.entitiesToResponseDtos(new ArrayList<>(hashtag.getTweets()));
    }

}
