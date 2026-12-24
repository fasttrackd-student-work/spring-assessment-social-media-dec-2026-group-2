package com.cooksys.social_media.exceptions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
// response 404
public class NotFoundException extends RuntimeException{

    private static final long serialVersionUID = 1L;

    private String message;

}
