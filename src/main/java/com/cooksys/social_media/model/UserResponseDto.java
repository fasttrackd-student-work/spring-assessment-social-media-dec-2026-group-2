package com.cooksys.social_media.model;

import java.sql.Timestamp;

public record UserResponseDto(
    // add valiadation in service class
    String username, 
    ProfileDto profile,
    Timestamp joined
) {}
