package com.cooksys.social_media.model;

public record ProfileDto(
    String firstName,
    String lastName,
    String email,
    String phone
) {}
