package com.cooksys.social_media.model;

public record CredentialsDto(
    // to make sure these fields are required will add helper 
    // function that validates the credentials in the service class
    String username,
    String password
) {}
