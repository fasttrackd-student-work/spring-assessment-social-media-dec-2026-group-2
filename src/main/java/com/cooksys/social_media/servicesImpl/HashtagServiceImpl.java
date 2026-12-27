package com.cooksys.social_media.servicesImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cooksys.social_media.mappers.HashtagMapper;
import com.cooksys.social_media.model.HashtagDto;
import com.cooksys.social_media.repositories.HashtagRepository;
import com.cooksys.social_media.services.HashtagService;

import com.cooksys.social_media.exceptions.NotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HashtagServiceImpl implements HashtagService{
    private final HashtagRepository hashtagRepository;
    private final HashtagMapper hashtagMapper;

    @Override
    public List<HashtagDto> getAllHashtags() {
        return hashtagMapper.entitiesToDtos(hashtagRepository.findAll());
    }

    @Override
    public HashtagDto getHashtagByLabel(String label) {
        return hashtagMapper.entityToDto(hashtagRepository.findByLabel(label).orElseThrow(() -> new NotFoundException("No such hashtag")));
    }

    @Override
    public boolean validateHashtag(String label) {
        return hashtagRepository.existsByLabel(label);
    }
}
