package com.cooksys.social_media.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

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
  public TweetResponseDto createTweet(@RequestBody TweetRequestDto tweetRequestDto) {
    return tweetService.createTweet(tweetRequestDto);
  }

  @GetMapping("/{id}")
  public TweetResponseDto getTweet(@PathVariable Long id) {
    return tweetService.getTweet(id);
  }

  @DeleteMapping("/{id}")
  public TweetResponseDto deleteTweet(@RequestBody CredentialsDto credentialsDto, @PathVariable Long id) {
    return tweetService.deleteTweet(credentialsDto, id);
  }

  @PostMapping("/{id}/like")
  public void likeTweet(@RequestBody CredentialsDto credentialsDto, @PathVariable Long id) {
    tweetService.likeTweet(credentialsDto, id);
  }

  @PostMapping("/{id}/reply")
  public  TweetResponseDto createReply(@RequestBody TweetRequestDto tweetRequestDto, @PathVariable Long id) {
    return tweetService.createReply(tweetRequestDto, id);
  }

  @PostMapping("/{id}/repost")
  public  TweetResponseDto createRepost(@RequestBody CredentialsDto credentialsDto, @PathVariable Long id) {
    return tweetService.createRepost(credentialsDto, id);
  }

  @GetMapping("/{id}/tags")
  public  List<HashtagDto> getHashtags(@PathVariable Long id) {
    return tweetService.getHashtags(id);
  }

  @GetMapping("/{id}/likes")
  public  List<UserResponseDto> getLikes(@PathVariable Long id) {
    return tweetService.getLikes(id);
  }

  @GetMapping("/{id}/context")
  public  ContextDto getReplyChain(@PathVariable Long id) {
    return tweetService.getReplyChain(id);
  }

  @GetMapping("/{id}/replies")
  public  List<TweetResponseDto> getDirectReplies(@PathVariable Long id) {
    return tweetService.getDirectReplies(id);
  }

  @GetMapping("/{id}/reposts")
  public  List<TweetResponseDto> getDirectReposts(@PathVariable Long id) {
    return tweetService.getDirectReposts(id);
  }

  @GetMapping("/{id}/mentions")
  public  List<UserResponseDto> getMentions(@PathVariable Long id) {
    return tweetService.getMentions(id);
  }
}
