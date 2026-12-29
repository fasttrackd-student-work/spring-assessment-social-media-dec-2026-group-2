package com.cooksys.social_media.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.cooksys.social_media.model.CredentialsDto;
import com.cooksys.social_media.model.TweetResponseDto;
import com.cooksys.social_media.model.UserRequestDto;
import com.cooksys.social_media.model.UserResponseDto;
import com.cooksys.social_media.services.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<UserResponseDto> getUsers(){
        return userService.getUsers();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDto createUser(@RequestBody UserRequestDto userRequestDto){
        return userService.createUser(userRequestDto);
    }

    @GetMapping("/@{username}")
    @ResponseStatus(HttpStatus.OK)
    public UserResponseDto getUser(@PathVariable String username){
        return userService.getUser(username);
    }

    //Only the profile fields sent are changed: an empty profile changes nothing
    @PatchMapping("/@{username}")
    @ResponseStatus(HttpStatus.OK)
    public UserResponseDto updateUser(@PathVariable String username, @RequestBody UserRequestDto userRequestDto){
        return userService.updateUser(username, userRequestDto);
    }

    @DeleteMapping("/@{username}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public UserResponseDto deleteUser(@PathVariable String username, @RequestBody CredentialsDto credentialsDto){
        return userService.deleteUser(username, credentialsDto);
    }

    @PostMapping("/@{username}/follow")
    @ResponseStatus(HttpStatus.OK)
    public void followUser(@PathVariable String username, @RequestBody CredentialsDto credentialsDto){
        userService.followUser(username, credentialsDto);
    }

    @PostMapping("/@{username}/unfollow")
    @ResponseStatus(HttpStatus.OK)
    public void unfollowUser(@PathVariable String username, @RequestBody CredentialsDto credentialsDto){
        userService.unfollowUser(username, credentialsDto);
    }

    // will uncomment when TweetResponseDto is added
    @GetMapping("/@{username}/feed")
    @ResponseStatus(HttpStatus.OK)
    public List<TweetResponseDto> getFeed(@PathVariable String username){
        return userService.getFeed(username);
    }

    @GetMapping("/@{username}/tweets")
    @ResponseStatus(HttpStatus.OK)
    public List<TweetResponseDto> getTweets(@PathVariable String username){
        return userService.getTweets(username);
    }

    @GetMapping("/@{username}/mentions")
    @ResponseStatus(HttpStatus.OK)
    public List<TweetResponseDto> getMentions(@PathVariable String username){
        return userService.getMentions(username);
    }

    @GetMapping("/@{username}/followers")
    @ResponseStatus(HttpStatus.OK)
    public List<UserResponseDto> getFollowers(@PathVariable String username){
        return userService.getFollowers(username);
    }


    @GetMapping("/@{username}/following")
    @ResponseStatus(HttpStatus.OK)
    public List<UserResponseDto> getFollowing(@PathVariable String username){
        return userService.getFollowering(username); // TYPO WILL FIX AFTER IN INFRA BRANCH
    }

    
}
