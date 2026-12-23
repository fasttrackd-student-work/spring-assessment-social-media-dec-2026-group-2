package.com.cooksys.social-media.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@NoArgsConstructor
@Data
public class TweetResponseDto {
  
  private integer id;

  private UserResponseDto author;

  private Timestamp posted;

  private String content;

  private TweetResponseDto inReplyTo;

  private TweetResponseDto repostOf;
}
