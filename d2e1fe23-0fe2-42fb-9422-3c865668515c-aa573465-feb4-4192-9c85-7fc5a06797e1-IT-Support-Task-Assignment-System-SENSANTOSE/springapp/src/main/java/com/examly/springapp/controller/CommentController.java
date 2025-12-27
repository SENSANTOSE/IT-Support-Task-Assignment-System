package com.examly.springapp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/comments")
public class CommentController {
    @GetMapping("/{id}")
    public ResponseEntity<Void> getCommentById(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }
}
