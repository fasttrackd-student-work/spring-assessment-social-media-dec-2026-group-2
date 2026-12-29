package com.cooksys.social_media.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cooksys.social_media.entities.Profile;
import com.cooksys.social_media.entities.Tweet;
import com.cooksys.social_media.entities.User;
import com.cooksys.social_media.exceptions.BadRequestException;
import com.cooksys.social_media.exceptions.NotAuthorizedException;
import com.cooksys.social_media.exceptions.NotFoundException;
import com.cooksys.social_media.mappers.TweetMapper;
import com.cooksys.social_media.mappers.UserMapper;
import com.cooksys.social_media.model.CredentialsDto;
import com.cooksys.social_media.model.ProfileDto;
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
    private final TweetMapper tweetMapper;

    //Helper functions
    private boolean hasText(String s) {
        return s != null && !s.isBlank();
    }

    private boolean hasCredentialsAndProfile(UserRequestDto userRequestDto){
        return userRequestDto != null
            && userRequestDto.credentials() != null
            && userRequestDto.profile() != null
            && hasText(userRequestDto.credentials().username()) 
            && hasText(userRequestDto.credentials().password());
    }

    private boolean isValidForCreate(UserRequestDto userRequestDto){
        return hasCredentialsAndProfile(userRequestDto)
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

    private void addActiveTweets(User author, List<TweetResponseDto> feed){
        for(Tweet tweet: author.getTweets()){
            if(!tweet.isDeleted()){
                feed.add(tweetMapper.entityToResponseDto(tweet));
            }
        }
    }

    //Helper functions
    private boolean hasText(String s) {
        return s != null && !s.isBlank();
    }

    private boolean hasCredentialsAndProfile(UserRequestDto userRequestDto){
        return userRequestDto != null
            && userRequestDto.credentials() != null
            && userRequestDto.profile() != null
            && hasText(userRequestDto.credentials().username()) 
            && hasText(userRequestDto.credentials().password());
    }

    private boolean isValidForCreate(UserRequestDto userRequestDto){
        return hasCredentialsAndProfile(userRequestDto)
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
        if (!isValidForCreate(userRequestDto)) {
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
        User userToUpdate = checkAndGetActiveUser(username);

        if(!hasCredentialsAndProfile(userRequestDto)){
            throw new BadRequestException("User Request is not Valid");
        }

        if(!userToUpdate.getCredentials().getPassword().equals(userRequestDto.credentials().password())
            || !userToUpdate.getCredentials().getUsername().equals(userRequestDto.credentials().username())){
            throw new BadRequestException("Credentials don't match");
        }   
        
        Profile profileToUpdate = userToUpdate.getProfile();
        ProfileDto profileUpdates = userRequestDto.profile();

        if(hasText(profileUpdates.firstName())) 
            profileToUpdate.setFirstName(profileUpdates.firstName());
        if(hasText(profileUpdates.lastName()))        
            profileToUpdate.setLastName(profileUpdates.lastName());
        if(hasText(profileUpdates.email()))
            profileToUpdate.setEmail(profileUpdates.email());
        if(hasText(profileUpdates.phone()))
            profileToUpdate.setPhone(profileUpdates.phone());

        return userMapper.entityToDto(userRepository.saveAndFlush(userToUpdate));
    }

    @Override
    public UserResponseDto deleteUser(String username, CredentialsDto credentialsDto) {
        User userToDelete = credentialAuth(credentialsDto);

        if (!userToDelete.getCredentials().getUsername().equals(username)) {
            throw new NotAuthorizedException("Not authorized to delete this user");
        }

        userToDelete.setDeleted(true);
        userToDelete.getTweets().forEach(tweet -> tweet.setDeleted(true));

        return userMapper.entityToDto(userRepository.saveAndFlush(userToDelete));
    }

    @Override
    public void followUser(String username, CredentialsDto credentialsDto) {
        User userToUpdate = credentialAuth(credentialsDto);
        
        User userToFollow = checkAndGetActiveUser(username);

        if(userToFollow.getId().equals(userToUpdate.getId())){
            throw new BadRequestException("Can't follow yourself");
        }

        if(userToFollow.getFollowers().contains(userToUpdate)){
            throw new BadRequestException("Already following User: " + username);
        }

        userToUpdate.getFollowing().add(userToFollow);
        userToFollow.getFollowers().add(userToUpdate);

        userRepository.saveAndFlush(userToUpdate);
        userRepository.saveAndFlush(userToFollow);
    }

    @Override
    public void unfollowUser(String username, CredentialsDto credentialsDto) {
        User userToUpdate = credentialAuth(credentialsDto);
        
        User userToUnollow = checkAndGetActiveUser(username);

        if(userToUnollow.getId().equals(userToUpdate.getId())){
            throw new BadRequestException("Can't unfollow yourself");
        }

        if(!userToUnollow.getFollowers().contains(userToUpdate)){
            throw new BadRequestException("Not following User: " + username);
        }

        userToUpdate.getFollowing().remove(userToUnollow);
        userToUnollow.getFollowers().remove(userToUpdate);

        userRepository.saveAndFlush(userToUpdate);
        userRepository.saveAndFlush(userToUnollow);
    }

    @Override
    public List<TweetResponseDto> getFeed(String username) {
        User user = checkAndGetActiveUser(username);

        List<TweetResponseDto> feed = new ArrayList<>();

        addActiveTweets(user, feed);

        for (User followedUser : user.getFollowing()) {
            if(!followedUser.isDeleted())
                addActiveTweets(followedUser, feed);
        }

        return feed;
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
        List<UserResponseDto> followers = new ArrayList<>();

        User user = checkAndGetActiveUser(username);

        for(User followingUser: user.getFollowers()){
            if(!followingUser.isDeleted())
                followers.add(userMapper.entityToDto(followingUser));
        }

        return followers;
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
