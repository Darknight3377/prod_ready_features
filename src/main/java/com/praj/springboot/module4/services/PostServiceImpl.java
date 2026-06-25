package com.praj.springboot.module4.services;

import com.praj.springboot.module4.dto.PostDTO;
import com.praj.springboot.module4.entities.PostEntity;
import com.praj.springboot.module4.exceptions.ResourceNotFoundException;
import com.praj.springboot.module4.repositories.PostRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService{

    private final PostRepository postRepository;
    private final ModelMapper modelMapper;
    @Override
    public List<PostDTO> getAllPosts() {
        return postRepository.findAll()
                .stream()
                .map(postEntity -> modelMapper.map(postEntity, PostDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public PostDTO createPost(PostDTO inputPost) {
        PostEntity postEntity = modelMapper.map(inputPost, PostEntity.class);
        return modelMapper.map(postRepository.save(postEntity), PostDTO.class);
    }

    @Override
    public PostDTO getPostById(Long postId) {
        PostEntity postEntity = postRepository
                .findById(postId)
                .orElseThrow(()-> new ResourceNotFoundException("Resource not found exception"));
        return modelMapper.map(postEntity, PostDTO.class);
    }

    public PostDTO updatePost(PostDTO inputPost, Long postId) {
        PostEntity olderPost = postRepository
                .findById(postId)
                .orElseThrow(()-> new ResourceNotFoundException("Resource not found exception"));
        inputPost.setId(postId);
        modelMapper.map(inputPost, olderPost);
        PostEntity postEntity = postRepository.save(olderPost);
        return modelMapper.map(postEntity, PostDTO.class);

    }
}
