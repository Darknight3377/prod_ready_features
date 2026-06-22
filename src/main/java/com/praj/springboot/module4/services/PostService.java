package com.praj.springboot.module4.services;

import com.praj.springboot.module4.dto.PostDTO;
import org.springframework.stereotype.Service;

import java.util.List;

public interface PostService {

    List<PostDTO> getAllPosts();

    PostDTO createPost(PostDTO inputPost);

    PostDTO getPostById(Long postId);
}
