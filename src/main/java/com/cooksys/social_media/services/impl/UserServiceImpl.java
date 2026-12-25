package com.cooksys.social_media.services.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cooksys.social_media.entities.User;
import com.cooksys.social_media.exceptions.BadRequestException;
import com.cooksys.social_media.exceptions.NotAuthorizedException;
import com.cooksys.social_media.exceptions.NotFoundException;
import com.cooksys.social_media.mappers.UserMapper;
import com.cooksys.social_media.model.CredentialsDto;
import com.cooksys.social_media.model.TweetResponseDto;
import com.cooksys.social_media.model.UserRequestDto;
import com.cooksys.social_media.model.UserResponseDto;
import com.cooksys.social_media.repositories.UserRepository;
import com.cooksys.social_media.services.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

    // add repository and mapper
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    //Helper functions
    private boolean hasText(String s) {
        return s != null && !s.isBlank();
    }

    private boolean validateUserRequestDto(UserRequestDto userRequestDto){
        return userRequestDto != null
            && userRequestDto.credentials() != null
            && userRequestDto.profile() != null
            && hasText(userRequestDto.credentials().username()) 
            && hasText(userRequestDto.credentials().password()) 
            && hasText(userRequestDto.profile().email());
    }

    private User credentialAuth(CredentialsDto credentialsDto){
        if (credentialsDto == null
            || !hasText(credentialsDto.username())
            || !hasText(credentialsDto.password())) {
            throw new BadRequestException("Username and password are required");
        }

        Optional<User> optionalUser = userRepository.findByCredentialsUsernameAndDeletedFalse(credentialsDto.username());
        
        if(!optionalUser.isEmpty()){
            User user = optionalUser.get();
            if(user.getCredentials().getPassword().equals(credentialsDto.password())){
                return user;
            }
        }

        throw new NotAuthorizedException("Invalid username or password"); 
    }

    private User checkAndGetActiveUser(String username){
        Optional<User> optionalUser = userRepository.findByCredentialsUsernameAndDeletedFalse(username);
        if(optionalUser.isEmpty()){
            throw new NotFoundException("User doesn't exist or has been deleted");
        }
        
        return optionalUser.get();
    }

    @Override
    public List<UserResponseDto> getUsers() {
        return userMapper.entitiesToDtos(userRepository.findAllByDeletedFalse());
    }

    @Override
    public UserResponseDto createUser(UserRequestDto userRequestDto) {
        if (!validateUserRequestDto(userRequestDto)) {
            throw new BadRequestException("Request is not valid");
        }

        String username = userRequestDto.credentials().username();
        Optional<User> optionalUser = userRepository.findByCredentialsUsername(username);

        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            String password = userRequestDto.credentials().password();

            if (!user.isDeleted() || !user.getCredentials().getPassword().equals(password)) {
                throw new BadRequestException("Username is not available");
            }

            user.setDeleted(false);
            user.getTweets().forEach(tweet -> tweet.setDeleted(false));
            return userMapper.entityToDto(userRepository.saveAndFlush(user));
        }

        User userToSave = userMapper.dtoToEntity(userRequestDto);
        return userMapper.entityToDto(userRepository.saveAndFlush(userToSave));
    }

    @Override
    public UserResponseDto getUser(String username) {
        return userMapper.entityToDto(checkAndGetActiveUser(username));
    }

    @Override
    public UserResponseDto updateUser(String username, UserRequestDto userRequestDto) {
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

}
