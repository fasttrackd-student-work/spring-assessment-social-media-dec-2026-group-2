package com.cooksys.social_media.services;

import java.util.List;

import com.cooksys.social_media.model.OrderRequestDto;
import com.cooksys.social_media.model.OrderResponseDto;
import com.cooksys.social_media.model.UserResponseDto;
import com.cooksys.social_media.model.CredentialsDto;
import com.cooksys.social_media.model.ContextDto;

public interface OrderService {
  
  List<TweetResponseDto> listAllTweets();

  TweetResponseDto createTweet(TweetRequestDto tweetRequestDto);

  TweetResponseDto getTweet(Long id);

  TweetResponseDto deleteTweet(Long id);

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
