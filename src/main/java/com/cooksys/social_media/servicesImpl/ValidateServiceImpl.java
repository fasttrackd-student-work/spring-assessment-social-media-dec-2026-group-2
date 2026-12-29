package com.cooksys.social_media.servicesImpl;

import org.springframework.stereotype.Service;

import com.cooksys.social_media.repositories.HashtagRepository;
import com.cooksys.social_media.repositories.UserRepository;
import com.cooksys.social_media.services.ValidateService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ValidateServiceImpl implements ValidateService {
    private final HashtagRepository hashtagRepository;
    private final UserRepository userRepository;

    @Override
    public boolean validateHashtag(String label) {
        return hashtagRepository.existsByLabel(label);
    }
    @Override
    public boolean validateUsernameExists(String username) {
        return userRepository.existsByCredentialsUsernameAndDeletedFalse(username);
    }
    @Override
    public boolean validateUsernameAvailable(String username) {
        return !userRepository.existsByCredentialsUsernameAndDeletedFalse(username);
    }  

}
