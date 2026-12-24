package com.cooksys.social_media.servicesImpl;

import org.springframework.stereotype.Service;

import com.cooksys.social_media.repositories.HashtagRepository;
import com.cooksys.social_media.services.ValidateService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ValidateServiceImpl implements ValidateService {
    private final HashtagRepository hashtagRepository;
    //private final UserRepository userRepository;

    @Override
    public boolean validateHashtag(String label) {
        return hashtagRepository.existsByLabel(label);
    }
    @Override
    public boolean findUsernameExists(String username) {
        // Add when user repository is implemented
        return false;
    }
    @Override
    public boolean findUsernameAvailable(String username) {
        // Add when user repository is implemented
        return false;
    }
    
    

}
