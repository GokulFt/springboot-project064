package com.examly.springapp.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Comment;
import com.examly.springapp.model.Grievance;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.CommentRepository;
import com.examly.springapp.repository.GrievanceRepository;
import com.examly.springapp.repository.UserRepository;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentRepository commentRepository;
    @Autowired
    private GrievanceRepository grievanceRepo;
    @Autowired
    private UserRepository userRepo;
    @Override
    public Comment addComment(Comment comment) {
        Grievance grieve = grievanceRepo.findById(comment.getGrievance().getGrievanceId()).orElseThrow();
        User user  = userRepo.findById(comment.getUser().getUserId()).orElseThrow();
       
        comment.setGrievance(grieve);
        comment.setUser(user);
        return commentRepository.save(comment);
    }

    @Override
    public List<Comment> getAllComments() {
        return commentRepository.findAll();
    }

    @Override
    public Comment getCommentById(Long id) {
        return commentRepository.findById(id)
                .orElseThrow(NoSuchElementException::new);
    }

    @Override
    public Comment updateComment(Long id, Comment comment) {
        Comment existing = getCommentById(id);

        existing.setContent(comment.getContent());
        existing.setInternal(comment.isInternal());

        return commentRepository.save(existing);
    }
}
