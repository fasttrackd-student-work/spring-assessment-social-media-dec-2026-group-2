package com.cooksys.social_media.mappers;

import java.util.List;

import org.mapstruct.Mapper;

import com.cooksys.social_media.entities.Tweet;
import com.cooksys.social_media.model.TweetRequestDto;
import com.cooksys.social_media.model.TweetResponseDto;


@Mapper(componentModel = "spring", uses = {CredentialsMapper.class})
public interface TweetMapper {
  Tweet requestDtoToEntity(TweetRequestDto tweetRequestDto);

  TweetResponseDto entityToResponseDto(Tweet tweet);

  List<TweetResponseDto> entitiesToResponseDtos(List<Tweet> tweets);
}
