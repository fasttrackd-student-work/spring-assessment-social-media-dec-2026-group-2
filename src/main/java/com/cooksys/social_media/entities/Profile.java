package com.cooksys.social_media.entities;

import jakarta.persistence.Embeddable;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
// had to search up if embeddable classes need getters and setters
public class Profile {
    private String firstName;
    private String lastName;
    private String email;   
    private String phone;
}
