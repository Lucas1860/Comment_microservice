package com.cmsblog.Comment_microservice.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document("comments")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Comment {

    @Id
    private String id;

    private String postId;
    private String userId;
    private String username;

    private String text;
    private LocalDateTime createdAt;
}
