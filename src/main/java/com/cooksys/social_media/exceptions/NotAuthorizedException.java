package com.cooksys.social_media.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
//401 or 403 response
public class NotAuthorizedException extends RuntimeException{
    private static final long serialVersionUID = 1L;

    private String message;
}
