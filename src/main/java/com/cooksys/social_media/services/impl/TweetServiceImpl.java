package com.cooksys.social_media.services.impl;

import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cooksys.social_media.entities.Tweet;
import com.cooksys.social_media.entities.User;
import com.cooksys.social_media.entities.Hashtag;
import com.cooksys.social_media.entities.Credentials;
import com.cooksys.social_media.mappers.TweetMapper;
import com.cooksys.social_media.mappers.HashtagMapper;
import com.cooksys.social_media.mappers.UserMapper;
import com.cooksys.social_media.mappers.CredentialsMapper;
import com.cooksys.social_media.model.TweetRequestDto;
import com.cooksys.social_media.model.TweetResponseDto;
import com.cooksys.social_media.model.UserResponseDto;
import com.cooksys.social_media.model.CredentialsDto;
import com.cooksys.social_media.model.HashtagDto;
import com.cooksys.social_media.model.ContextDto;
import com.cooksys.social_media.repositories.TweetRepository;
import com.cooksys.social_media.services.TweetService;
import com.cooksys.social_media.repositories.UserRepository;
import com.cooksys.social_media.repositories.HashtagRepository;
import com.cooksys.social_media.exceptions.BadRequestException;
import com.cooksys.social_media.exceptions.NotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TweetServiceImpl implements TweetService {
  
  private final TweetRepository tweetRepository;
  private final UserRepository userRepository;
  private final HashtagRepository hashtagRepository;

  private final TweetMapper tweetMapper;
  private final CredentialsMapper credentialsMapper;
  private final HashtagMapper hashtagMapper;
  private final UserMapper userMapper;
  
  public static List<String> parseRegex(String text, String regex) {
    return Pattern.compile(regex)
                  .matcher(text)
                  .results()
                  .map(matchResult -> matchResult.group(1))
                  .toList();
  }

  @Override
  public List<TweetResponseDto> listAllTweets() {
    
    List<Tweet> tweets = tweetRepository.findAllByDeletedFalseOrderByPostedDesc();

    List<TweetResponseDto> tweetsDto = new ArrayList<>();

    for (Tweet t : tweets) {
      tweetsDto.add(tweetMapper.entityToResponseDto(t));
    }

    return tweetsDto;
  }

  @Override
  public TweetResponseDto createTweet(TweetRequestDto tweetRequestDto) {
  
    if (tweetRequestDto.getCredentials() == null) {
      throw new BadRequestException("Bad Request");}
    Credentials credentials = credentialsMapper.dtoToEntity(tweetRequestDto.getCredentials());

    User user = userRepository.findByCredentialsUsernameAndCredentialsPasswordAndDeletedFalse(credentials.getUsername(), credentials.getPassword()).orElseThrow(() -> new NotFoundException("User not found"));

    if (tweetRequestDto.getContent() == null || tweetRequestDto.getContent().isBlank()){
      
      throw new BadRequestException("Bad Request");
    }

    String content = tweetRequestDto.getContent();

    Tweet t = tweetMapper.requestDtoToEntity(tweetRequestDto);
    List<String> hashtags = new ArrayList<>();
    List<String> mentions = new ArrayList<>();

    if(!(content.isBlank())) {
      hashtags = parseRegex(content, "(?<!\\S)#([a-zA-Z0-9_]+)");
      mentions = parseRegex(content, "(?<!\\S)@([a-zA-Z0-9_]+)");
    }

    if (!(hashtags.isEmpty())) {
      for (String tag : hashtags) {
          
        Hashtag hashtag = hashtagRepository.findByLabel(tag)
          .orElseGet(() -> {
            Hashtag newHashtag = new Hashtag();
            newHashtag.setLabel(tag);
            return newHashtag;
          });
        
        hashtag.getTweets().add(t);
        hashtagRepository.saveAndFlush(hashtag);
        t.getHashtags().add(hashtag);
      }

      if (!(mentions.isEmpty())) {
        for (String mention : mentions) {

          Optional<User> mentioned = userRepository.findByCredentialsUsernameAndDeletedFalse(mention);
          if (mentioned.isPresent()) {
            User mentionedUser = mentioned.get();
            t.getMentions().add(mentionedUser);
            mentionedUser.getMentions().add(t);
            userRepository.saveAndFlush(mentionedUser);
          }
        }
      }

      user.getTweets().add(t);
      userRepository.saveAndFlush(user);
      t.setAuthor(user);

      tweetRepository.saveAndFlush(t);


    }
    return tweetMapper.entityToResponseDto(tweetRepository.saveAndFlush(t));
  }

  @Override
  public TweetResponseDto getTweet(Long id) {
    return tweetMapper.entityToResponseDto(tweetRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new NotFoundException("Tweet not found")));
  }

  @Override
  public TweetResponseDto deleteTweet(CredentialsDto credentialsDto, Long id) {

    Credentials credentials = credentialsMapper.dtoToEntity(credentialsDto);
    User user = userRepository.findByCredentialsUsernameAndCredentialsPasswordAndDeletedFalse(credentials.getUsername(), credentials.getPassword()).orElseThrow(() -> new NotFoundException("User not found"));
    Tweet tweet = tweetRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new NotFoundException("Tweet not found"));

    tweet.setDeleted(true);
    tweetRepository.saveAndFlush(tweet);

    return tweetMapper.entityToResponseDto(tweet);
  }

  @Override
  public void likeTweet(CredentialsDto credentialsDto, Long id) {

    Credentials credentials = credentialsMapper.dtoToEntity(credentialsDto);
    User user = userRepository.findByCredentialsUsernameAndCredentialsPasswordAndDeletedFalse(credentials.getUsername(), credentials.getPassword()).orElseThrow(() -> new NotFoundException("User not found"));
    Tweet tweet = tweetRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new NotFoundException("Tweet not found"));

    user.getLikedTweets().add(tweet);
    tweet.getLikes().add(user);
    userRepository.saveAndFlush(user);
  }

  @Override
  public TweetResponseDto createReply(TweetRequestDto tweetRequestDto, Long id) {

    Tweet newTweet = tweetMapper.requestDtoToEntity(tweetRequestDto);
    Tweet repliedToTweet = tweetRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new NotFoundException("Tweet not found"));
    Credentials credentials = credentialsMapper.dtoToEntity(tweetRequestDto.getCredentials());
    User user = userRepository.findByCredentialsUsernameAndCredentialsPasswordAndDeletedFalse(credentials.getUsername(), credentials.getPassword()).orElseThrow(() -> new NotFoundException("User not found"));

    if (newTweet.getContent().isBlank()) throw new BadRequestException("Bad Request");

    String content = newTweet.getContent();

    List<String> hashtags = new ArrayList<>();
    List<String> mentions = new ArrayList<>();

    if(!(content.isBlank())) {
      hashtags = parseRegex(content, "(?<!\\S)#([a-zA-Z0-9_]+)");
      mentions = parseRegex(content, "(?<!\\S)@([a-zA-Z0-9_]+)");
    }

    newTweet.setAuthor(user);
    newTweet.setInReplyTo(repliedToTweet);

    if (!(hashtags.isEmpty())) {
      for (String tag : hashtags) {
          
        Hashtag hashtag = hashtagRepository.findByLabel(tag)
          .orElseGet(() -> {
            Hashtag newHashtag = new Hashtag();
            newHashtag.setLabel(tag);
            return newHashtag;
          });
        
        hashtag.getTweets().add(newTweet);
        hashtagRepository.saveAndFlush(hashtag);
        newTweet.getHashtags().add(hashtag);
      }

      if (!(mentions.isEmpty())) {
        for (String mention : mentions) {

          User mentioned = userRepository.findByCredentialsUsernameAndDeletedFalse(mention).orElseThrow(() -> new BadRequestException("Bad Request"));
          newTweet.getMentions().add(mentioned);
          mentioned.getMentions().add(newTweet);
          userRepository.saveAndFlush(mentioned);
        }
      }

      user.getTweets().add(newTweet); 
      userRepository.saveAndFlush(user);

    }

    return tweetMapper.entityToResponseDto(tweetRepository.saveAndFlush(newTweet));
  }

  @Override
  public TweetResponseDto createRepost(CredentialsDto credentialsDto, Long id) {

    System.out.println("==============================================");
    System.out.println("Create Repost called");
    System.out.println("==============================================");
    
    Credentials credentials = credentialsMapper.dtoToEntity(credentialsDto);
    User user = userRepository.findByCredentialsUsernameAndCredentialsPasswordAndDeletedFalse(credentials.getUsername(), credentials.getPassword()).orElseThrow(() -> new NotFoundException("User not found"));
    Tweet originalTweet = tweetRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new NotFoundException("Tweet not found"));

    Tweet repost = new Tweet();

    repost.setAuthor(user);
    repost.setRepostOf(originalTweet);
    repost.setMentions(List.copyOf(originalTweet.getMentions()));
    repost.setHashtags(List.copyOf(originalTweet.getHashtags()));

    return tweetMapper.entityToResponseDto(tweetRepository.saveAndFlush(repost));
  }

  @Override
  public List<HashtagDto> getHashtags(Long id) {

    Tweet tweet = tweetRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new NotFoundException("Tweet not found"));
    
    return hashtagMapper.entitiesToDtos(new ArrayList<Hashtag>(tweet.getHashtags()));

  }

  @Override
  public List<UserResponseDto> getLikes(Long id) {

    Tweet tweet = tweetRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new NotFoundException("Tweet not found"));

    return userMapper.entitiesToDtos(tweet.getLikes());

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
    getAfterReplyChain(target, after);
    after.sort((t1, t2) -> t1.getPosted().compareTo(t2.getPosted()));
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
    before.sort((t1, t2) -> t1.getPosted().compareTo(t2.getPosted()));
    return before;
  }

  private List<TweetResponseDto> getAfterReplyChain(Tweet tweet, List<TweetResponseDto> after) {
    List<Tweet> replies = tweetRepository.findAllByInReplyToId(tweet.getId());
    for (Tweet reply : replies) {
      after.add(tweetMapper.entityToResponseDto(reply));
      getAfterReplyChain(reply, after);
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

    Tweet tweet = tweetRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new NotFoundException("Tweet not found"));
    List<Tweet> tweetList = tweetRepository.findAllByRepostOfNotNull();
    List<Tweet> directReposts = new ArrayList<>();

    if (!(tweetList.isEmpty())) {
      for (Tweet t : tweetList) {
        if (t.isDeleted() == false && t.getRepostOf().equals(tweet)) {
          directReposts.add(t);
        }
      }
    }

    return tweetMapper.entitiesToResponseDtos(directReposts);

  }

  @Override
  public List<UserResponseDto> getMentions(Long id) {
    
    Tweet tweet = tweetRepository.findByIdAndDeletedFalse(id).orElseThrow(() -> new NotFoundException("Tweet not found"));
    List<User> mentions = tweet.getMentions();
    List<User> directMentions = new ArrayList<>();

    for (User u : mentions) {
      if (u.isDeleted() == false) {
        directMentions.add(u);
      }
    }

    return userMapper.entitiesToDtos(directMentions);
  }
}
