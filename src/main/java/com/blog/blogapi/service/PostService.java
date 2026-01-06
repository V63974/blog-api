package com.blog.blogapi.service;

import com.blog.blogapi.model.Post;
import org.springframework.data.domain.Page;

public interface PostService {

    Post createPost(Post post);

    Page<Post> getAllPosts(int page, int size);

    Post getPostById(Long id);

    Post updatePost(Long id, Post post);

    void deletePost(Long id);
}
