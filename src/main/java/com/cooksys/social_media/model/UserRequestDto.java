package com.cooksys.social_media.model;

public record UserRequestDto(
    // add validation in service file
    CredentialsDto credentialsDto,
    ProfileDto profileDto
) {}
