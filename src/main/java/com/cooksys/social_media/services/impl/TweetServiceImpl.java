package com.cooksys.social_media.services.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.cooksys.social_media.entities.Tweet;
import com.cooksys.social_media.exceptions.NotFoundException;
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
    throw new UnsupportedOperationException("TODO");
  }

  @Override
  public TweetResponseDto createTweet(TweetRequestDto tweetRequestDto) {
    throw new UnsupportedOperationException("TODO");
  }

  @Override
  public TweetResponseDto getTweet(Long id) {
    return tweetMapper.entityToResponseDto(tweetRepository.findById(id)
    .orElseThrow(() -> new NotFoundException("Tweet not found")));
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
    Tweet target = tweetRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("Tweet not found")); // Checks if tweet exists
    ContextDto contextDto = new ContextDto();
    contextDto.setTarget(tweetMapper.entityToResponseDto(target));

    List<TweetResponseDto> before = new ArrayList<>();
    List<TweetResponseDto> after = new ArrayList<>();
    before.addAll(getBeforeReplyChain(target));
    after.addAll(getAfterReplyChain(target));
    contextDto.setBefore(before);
    contextDto.setAfter(after);
    return contextDto;
  }

  private List<TweetResponseDto> getBeforeReplyChain(Tweet tweet) {
    List<TweetResponseDto> before = new ArrayList<>();
    while (tweet.getInReplyTo() != null) {
      tweet = tweet.getInReplyTo();
      before.add(tweetMapper.entityToResponseDto(tweet));
    }
    return before;
  }

  private List<TweetResponseDto> getAfterReplyChain(Tweet tweet) {
    List<TweetResponseDto> after = new ArrayList<>();
    List<Tweet> replies = tweetRepository.findAllByInReplyToId(tweet.getId());
    for (Tweet reply : replies) {
      after.add(tweetMapper.entityToResponseDto(reply));
      after.addAll(getAfterReplyChain(reply));
    }
    return after;
  }

  @Override
  public List<TweetResponseDto> getDirectReplies(Long id) {
    Tweet tweet = tweetRepository.findById(id)
        .orElseThrow(() -> new NotFoundException("Tweet not found")); // Checks if tweet exists
    List<TweetResponseDto> replies = new ArrayList<>();
    replies.addAll(tweetMapper.entitiesToResponseDtos(tweetRepository.findAllByInReplyToId(id)));
    replies.sort((t1, t2) -> t1.getPosted().compareTo(t2.getPosted()));
    return replies;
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
