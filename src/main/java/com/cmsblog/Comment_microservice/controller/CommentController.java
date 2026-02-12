package com.cmsblog.Comment_microservice.controller;

import com.cmsblog.Comment_microservice.entity.Comment;
import com.cmsblog.Comment_microservice.service.CommentService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService service;

    @GetMapping("/post/{postId}")
    public List<Comment> getByPost(@PathVariable String postId) {
        return service.getByPost(postId);
    }

    @PostMapping
    public Comment create(@RequestBody Comment comment) {
        return service.create(comment);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}
