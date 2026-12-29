package com.cooksys.social_media.services;

import java.util.List;

import com.cooksys.social_media.model.CredentialsDto;
import com.cooksys.social_media.model.TweetResponseDto;
import com.cooksys.social_media.model.UserRequestDto;
import com.cooksys.social_media.model.UserResponseDto;

public interface UserService {

    List<UserResponseDto> getUsers();

    UserResponseDto createUser(UserRequestDto userRequestDto);

    UserResponseDto getUser(String username);

    //Only the profile fields sent are changed: an empty profile changes nothing
    UserResponseDto updateUser(String username, UserRequestDto userRequestDto);

    UserResponseDto deleteUser(String username, CredentialsDto credentialsDto);

    void followUser(String username, CredentialsDto credentialsDto);

    void unfollowUser(String username, CredentialsDto credentialsDto);

    List<TweetResponseDto> getFeed(String username);

    List<TweetResponseDto> getTweets(String username);

    List<TweetResponseDto> getMentions(String username);

    List<UserResponseDto> getFollowers(String username);

    List<UserResponseDto> getFollowering(String username);

    boolean validateUsernameExists(String username);

}
