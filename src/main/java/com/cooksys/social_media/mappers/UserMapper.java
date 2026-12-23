package com.cooksys.social_media.mappers;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.cooksys.social_media.entities.User;
import com.cooksys.social_media.model.UserRequestDto;
import com.cooksys.social_media.model.UserResponseDto;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target="username", source="credentials.username")
    UserResponseDto entityToDto(User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "joined", ignore = true)
    @Mapping(target = "following", ignore = true)
    @Mapping(target = "followers", ignore = true)
    User dtoToEntity(UserRequestDto userRequestDto);

    List<UserResponseDto> entitiesToDtos(List<User> users);

}
