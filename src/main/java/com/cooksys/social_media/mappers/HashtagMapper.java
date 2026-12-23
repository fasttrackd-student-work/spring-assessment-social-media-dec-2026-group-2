package com.cooksys.social_media.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.cooksys.social_media.entities.Hashtag;
import com.cooksys.social_media.model.HashtagDto;

@Mapper(componentModel = "spring")
public interface HashtagMapper {

    HashtagDto entityToDto(Hashtag hashtag);
    
    @Mapping(target = "id", ignore = true)
    Hashtag dtoToEntity(HashtagDto hashtagDto);

}
