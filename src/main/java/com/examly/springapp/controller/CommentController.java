package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Comment;
import com.examly.springapp.service.CommentService;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

  
    @PostMapping
    public ResponseEntity<Comment> addComment(
            @RequestBody Comment comment) {

        return new ResponseEntity<>(
                commentService.addComment(comment),
                HttpStatus.CREATED);
    }

    
    @GetMapping
    public ResponseEntity<List<Comment>> getAllComments() {
        return ResponseEntity.ok(
                commentService.getAllComments());
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<Comment> getCommentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                commentService.getCommentById(id));
    }

   
    @PutMapping("/{id}")
    public ResponseEntity<Comment> updateComment(
            @PathVariable Long id,
            @RequestBody Comment comment) {

        return ResponseEntity.ok(
                commentService.updateComment(id, comment));
    }
}
