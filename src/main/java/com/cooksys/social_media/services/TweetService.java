package com.cooksys.social_media.services;

import java.util.List;

import com.cooksys.social_media.model.TweetRequestDto;
import com.cooksys.social_media.model.TweetResponseDto;
import com.cooksys.social_media.model.UserResponseDto;
import com.cooksys.social_media.model.CredentialsDto;
import com.cooksys.social_media.model.HashtagDto;
import com.cooksys.social_media.model.ContextDto;

public interface TweetService {
  
  List<TweetResponseDto> listAllTweets();

  TweetResponseDto createTweet(TweetRequestDto tweetRequestDto);

  TweetResponseDto getTweet(Long id);

  TweetResponseDto deleteTweet(CredentialsDto credentialsDto, Long id);

  void likeTweet(CredentialsDto credentialsDto, Long id);

  TweetResponseDto createReply(TweetRequestDto tweetRequestDto, Long id);

  TweetResponseDto createRepost(CredentialsDto credentialsDto, Long id);

  List<HashtagDto> getHashtags(Long id);

  List<UserResponseDto> getLikes(Long id);

  ContextDto getReplyChain(Long id);

  List<TweetResponseDto> getDirectReplies(Long id);

  List<TweetResponseDto> getDirectReposts(Long id);

  List<UserResponseDto> getMentions(Long id);
}
