package com.cooksys.social_media.model;

import java.sql.Timestamp;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class HashtagDto {
    String label;
    Timestamp firstUsed;
    Timestamp lastUsed;
}
