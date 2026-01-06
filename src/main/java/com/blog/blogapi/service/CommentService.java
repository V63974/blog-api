package com.blog.blogapi.service;

import com.blog.blogapi.model.Comment;
import org.springframework.data.domain.Page;

public interface CommentService {

    Comment addComment(Comment comment);

    Page<Comment> getCommentsByPostId(Long postId, int page, int size);
}
