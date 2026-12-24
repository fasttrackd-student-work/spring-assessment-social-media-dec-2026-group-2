package com.cooksys.social_media.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cooksys.social_media.model.TweetRequestDto;
import com.cooksys.social_media.model.TweetResponseDto;
import com.cooksys.social_media.model.UserResponseDto;
import com.cooksys.social_media.model.ContextDto;
import com.cooksys.social_media.model.CredentialsDto;
import com.cooksys.social_media.model.HashtagDto;
import com.cooksys.social_media.services.TweetService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/tweets")
@AllArgsConstructor
public class TweetController {

  private TweetService tweetService;

  @GetMapping
  public List<TweetResponseDto> listAllTweets() {
    return tweetService.listAllTweets();
  }

  @PostMapping
  public TweetResponseDto createTweet(TweetRequestDto tweetRequestDto) {
    return tweetService.createTweet(tweetRequestDto);
  }

  @GetMapping("/{id}")
  public TweetResponseDto getTweet(Long id) {
    return tweetService.getTweet(id);
  }

  @DeleteMapping("/{id}")
  public TweetResponseDto deleteTweet(Long id) {
    return tweetService.deleteTweet(id);
  }

  @PostMapping("/{id}/like")
  public void likeTweet(CredentialsDto credentialsDto, Long id) {
    tweetService.likeTweet(credentialsDto, id);
  }

  @PostMapping("/{id}/reply")
  public  TweetResponseDto createReply(TweetRequestDto tweetRequestDto, Long id) {
    return tweetService.createReply(tweetRequestDto, id);
  }

  @PostMapping("/{id}/repost")
  public  TweetResponseDto createRepost(CredentialsDto credentialsDto, Long id) {
    return tweetService.createRepost(credentialsDto, id);
  }

  @GetMapping("/{id}/tags")
  public  List<HashtagDto> getHashtags(Long id) {
    return tweetService.getHashtags(id);
  }

  @GetMapping("/{id}/likes")
  public  List<UserResponseDto> getLikes(Long id) {
    return tweetService.getLikes(id);
  }

  @GetMapping("/{id}/context")
  public  ContextDto getReplyChain(Long id) {
    return tweetService.getReplyChain(id);
  }

  @GetMapping("/{id}/replies")
  public  List<TweetResponseDto> getDirectReplies(Long id) {
    return tweetService.getDirectReplies(id);
  }

  @GetMapping("/{id}/reposts")
  public  List<TweetResponseDto> getDirectReposts(Long id) {
    return tweetService.getDirectReposts(id);
  }

  @GetMapping("/{id}/mentions")
  public  List<UserResponseDto> getMentions(Long id) {
    return tweetService.getMentions(id);
  }
}
