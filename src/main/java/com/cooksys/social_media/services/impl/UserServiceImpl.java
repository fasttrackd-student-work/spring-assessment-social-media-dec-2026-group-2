package com.cooksys.social_media.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cooksys.social_media.mappers.UserMapper;
import com.cooksys.social_media.model.CredentialsDto;
import com.cooksys.social_media.model.TweetResponseDto;
import com.cooksys.social_media.model.UserResponseDto;
import com.cooksys.social_media.repositories.UserRepository;
// import com.cooksys.social_media.services.TweetResponseDto;
import com.cooksys.social_media.services.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

    // add repository and mapper
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public List<UserResponseDto> getUsers() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getUsers'");
    }

    @Override
    public UserResponseDto createUser(UserResponseDto userResponseDto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createUser'");
    }

    @Override
    public UserResponseDto getUser(String username) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getUser'");
    }

    @Override
    public UserResponseDto updateUser(String username, UserResponseDto userResponseDto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateUser'");
    }

    @Override
    public UserResponseDto deleteUser(String username, CredentialsDto credentialsDto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteUser'");
    }

    @Override
    public void followUser(String username, CredentialsDto credentialsDto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'followUser'");
    }

    @Override
    public void unfollowUser(String username, CredentialsDto credentialsDto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'unfollowUser'");
    }

    @Override
    public List<TweetResponseDto> getFeed(String username) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getFeed'");
    }

    @Override
    public List<TweetResponseDto> getTweets(String username) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getTweets'");
    }

    @Override
    public List<TweetResponseDto> getMentions(String username) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getMentions'");
    }

    @Override
    public List<UserResponseDto> getFollowers(String username) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getFollowers'");
    }

    @Override
    public List<UserResponseDto> getFollowering(String username) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getFollowering'");
    }

    @Override
    public boolean validateUsernameExists(String username) {
        return userRepository.existsByCredentialsUsernameAndDeletedFalse(username);
    }

}
