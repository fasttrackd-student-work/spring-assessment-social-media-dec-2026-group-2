package com.cooksys.social_media.model;

import java.util.List;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ContextDto {
  
  TweetResponseDto target;

  List<TweetResponseDto> before;

  List<TweetResponseDto> after;
}
