package com.blog.blogapi.service.impl;

import com.blog.blogapi.model.Comment;
import com.blog.blogapi.model.Post;
import com.blog.blogapi.repository.CommentRepository;
import com.blog.blogapi.repository.PostRepository;
import com.blog.blogapi.service.CommentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    public CommentServiceImpl(CommentRepository commentRepository,
                              PostRepository postRepository) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
    }

    @Override
    public Comment addComment(Comment comment) {

        if (comment.getPost() == null || comment.getPost().getId() == null) {
            throw new RuntimeException("Post ID is required");
        }

        Post post = postRepository.findById(comment.getPost().getId())
                .orElseThrow(() -> new RuntimeException("Post not found"));

        comment.setPost(post);

        return commentRepository.save(comment);
    }

    @Override
    public Page<Comment> getCommentsByPostId(Long postId, int page, int size) {
        return commentRepository.findByPostId(
                postId,
                PageRequest.of(page, size)
        );
    }
}
