package com.cooksys.social_media.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cooksys.social_media.model.HashtagDto;
import com.cooksys.social_media.model.TweetResponseDto;
import com.cooksys.social_media.services.HashtagService;

import lombok.RequiredArgsConstructor;

@RequestMapping("/tags")
@RestController
@RequiredArgsConstructor
public class HashtagController {
    private final HashtagService hashtagService;

    @GetMapping
    public List<HashtagDto> getAllHashtags() {
        return hashtagService.getAllHashtags();
    }

    @GetMapping("/{label}")
    public List<TweetResponseDto> getHashtagByLabel(@PathVariable String label) {
        return hashtagService.getHashtagByLabel(label);
    }
    
}
