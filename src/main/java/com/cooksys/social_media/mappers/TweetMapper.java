package com.cooksys.social-media.mappers;

import org.mapstruct.Mapper;

import com.cooksys.social-media.entities.Tweet;
import com.cooksys.social-media.model.TweetRequestDto;
import com.cooksys.social-media.model.TweetResponseDto;


@Mapper(componentModel = "spring")
public interface TweetMapper {
  Tweet requestDtoToEntity(TweetRequestDto tweetrequestdto);

  TweetResponseDto entityToResponseDto(Tweet tweet);

  List<TweetResponseDto> entitiesToResponseDtos(List<Tweet> tweets);
}
