package com.cooksys.social_media.services;

public interface ValidateService {
    boolean validateHashtag(String label);
    boolean validateUsernameExists(String username);
    boolean validateUsernameAvailable(String username);
}
