package com.cmsblog.Comment_microservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.cmsblog.Comment_microservice.entity.Comment;
import com.cmsblog.Comment_microservice.repo.CommentRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository repository;

    public List<Comment> getByPost(String postId) {
        return repository.findByPostIdOrderByCreatedAtDesc(postId);
    }

    public Comment create(Comment comment) {
        comment.setCreatedAt(LocalDateTime.now());
        return repository.save(comment);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }
}
