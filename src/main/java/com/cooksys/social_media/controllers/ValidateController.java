package com.cooksys.social_media.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.cooksys.social_media.services.ValidateService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class ValidateController {
    private final ValidateService validateService;

    @GetMapping("/validate/tag/exists/{label}")
    public boolean validateHashtag(@PathVariable String label) {
        return validateService.validateHashtag(label);
    }

    @GetMapping("/validate/username/exists/{username}")
    public boolean findUsernameExists(@PathVariable String username) {
        return validateService.findUsernameExists(username);
    }

    @GetMapping("/validate/username/available/{username}")
    public boolean findUsernameAvailable(@PathVariable String username) {
        return validateService.findUsernameAvailable(username);
    }

}

