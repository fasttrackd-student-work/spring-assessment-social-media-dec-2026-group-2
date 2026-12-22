package com.cooksys.social_media.model;

public record ProfileDto(
    String firstName,
    String lastName,
    // email is a required field, will add validaiton helper in service to check for email
    String email,
    String phone
) {}
