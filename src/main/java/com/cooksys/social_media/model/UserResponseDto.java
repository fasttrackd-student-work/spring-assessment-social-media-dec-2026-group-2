package com.cooksys.social_media.model;

import java.security.Timestamp;

public record UserResponseDto(
    // add valiadation in service class
    String username, 
    ProfileDto profile,
    Timestamp joined
) {}
