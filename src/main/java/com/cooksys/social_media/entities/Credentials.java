package com.cooksys.social_media.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
public class Credentials {

    @Column(nullable = false, unique = true)
    private String username; 
       
    @Column(nullable = false)
    private String password;
}
