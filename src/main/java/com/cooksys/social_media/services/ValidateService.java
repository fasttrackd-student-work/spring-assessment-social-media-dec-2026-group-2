package com.cooksys.social_media.services;

public interface ValidateService {
    boolean validateHashtag(String label);
    boolean findUsernameExists(String username);
    boolean findUsernameAvailable(String username);
}
