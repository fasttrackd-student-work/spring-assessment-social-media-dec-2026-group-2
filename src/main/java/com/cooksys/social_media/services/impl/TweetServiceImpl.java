package com.cooksys.social_media.services.impl;

import java.util.List;
import java.util.ArrayList;

import org.springframework.stereotype.Service;

import com.cooksys.social_media.entities.Tweet;
import com.cooksys.social_media.mappers.TweetMapper;
import com.cooksys.social_media.model.TweetRequestDto;
import com.cooksys.social_media.model.TweetResponseDto;
import com.cooksys.social_media.model.UserResponseDto;
import com.cooksys.social_media.model.CredentialsDto;
import com.cooksys.social_media.model.HashtagDto;
import com.cooksys.social_media.model.ContextDto;
import com.cooksys.social_media.repositories.TweetRepository;
import com.cooksys.social_media.services.TweetService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TweetServiceImpl implements TweetService {
  
  private final TweetRepository tweetRepository;

  private final TweetMapper tweetMapper;

  @Override
  public List<TweetResponseDto> listAllTweets() {
    
    List<Tweet> tweets = tweetRepository.findAll();

    List<TweetResponseDto> tweetsDto = new ArrayList<>();

    for (Tweet t : tweets) {
      tweetsDto.add(tweetMapper.entityToResponseDto(t));
    }

    return tweetsDto;
  }

  @Override
  public TweetResponseDto createTweet(TweetRequestDto tweetRequestDto) {
    throw new UnsupportedOperationException("TODO");
  }

  @Override
  public TweetResponseDto getTweet(Long id) {
    throw new UnsupportedOperationException("TODO");
  }

  @Override
  public TweetResponseDto deleteTweet(Long id) {
    throw new UnsupportedOperationException("TODO");
  }

  @Override
  public void likeTweet(CredentialsDto credentialsDto, Long id) {
    throw new UnsupportedOperationException("TODO");
  }

  @Override
  public TweetResponseDto createReply(TweetRequestDto tweetRequestDto, Long id) {
    throw new UnsupportedOperationException("TODO");
  }

  @Override
  public TweetResponseDto createRepost(CredentialsDto credentialsDto, Long id) {
    throw new UnsupportedOperationException("TODO");
  }

  @Override
  public List<HashtagDto> getHashtags(Long id) {
    throw new UnsupportedOperationException("TODO");
  }

  @Override
  public List<UserResponseDto> getLikes(Long id) {
    throw new UnsupportedOperationException("TODO");
  }

  @Override
  public ContextDto getReplyChain(Long id) {
    throw new UnsupportedOperationException("TODO");
  }

  @Override
  public List<TweetResponseDto> getDirectReplies(Long id) {
    throw new UnsupportedOperationException("TODO");
  }

  @Override
  public List<TweetResponseDto> getDirectReposts(Long id) {
    throw new UnsupportedOperationException("TODO");
  }

  @Override
  public List<UserResponseDto> getMentions(Long id) {
    throw new UnsupportedOperationException("TODO");
  }
}
