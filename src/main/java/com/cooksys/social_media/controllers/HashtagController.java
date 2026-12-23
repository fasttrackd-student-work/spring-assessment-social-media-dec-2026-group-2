package com.cooksys.social_media.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.cooksys.social_media.model.HashtagDto;
import com.cooksys.social_media.services.HashtagService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class HashtagController {
    private final HashtagService hashtagService;

    @GetMapping("/tags")
    public List<HashtagDto> getAllHashtags() {
        return hashtagService.getAllHashtags();
    }

    @GetMapping("/tags/{label}")
    public HashtagDto getHashtagByLabel(@PathVariable String label) {
        return hashtagService.getHashtagByLabel(label);
    }

    @GetMapping("/validate/tags/exists/{label}")
    public boolean validateHashtag(@PathVariable String label) {
        return hashtagService.validateHashtag(label);
    }
}
