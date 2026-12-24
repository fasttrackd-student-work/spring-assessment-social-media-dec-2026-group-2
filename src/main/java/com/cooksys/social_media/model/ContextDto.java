package com.cooksys.social_media.model;

import java.util.List;

import lombok.Data;
import lombok.NoArgsContstructor;

@Data
@NoArgsContstructor
public class ContextDto {
  
  TweetResponseDto target;

  List<TweetResponseDto> before;

  List<TweetResponseDto> after;
}
