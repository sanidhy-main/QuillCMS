package com.sanidhy.quillcms.mapper;

import org.springframework.stereotype.Component;
import com.sanidhy.quillcms.entity.Post;
import com.sanidhy.quillcms.dto.post.CreatePostDTO;
import com.sanidhy.quillcms.dto.post.UpdatePostDTO;
import com.sanidhy.quillcms.dto.post.PostResponseDTO;

@Component
public class PostMapper {
    public Post toEntity(CreatePostDTO dto) {
        Post post = new Post();

        post.setBody(dto.getBody());

        return post;
    }

    public Post toEntity(PostResponseDTO dto) {
        Post post = new Post();
        post.setId(dto.getId());
        post.setBody(dto.getBody());
        return post;
    }

    public PostResponseDTO toResponseDTO(Post post) {
        PostResponseDTO response = new PostResponseDTO();

        response.setId(post.getId());
        response.setBody(post.getBody());
        response.setLikes(post.getLikes().size());

        response.setUserId(post.getUser().getId());
        response.setUsername(post.getUser().getUsername());

        return response;
    }

    public void updateEntity(Post post, UpdatePostDTO dto) {
        if (dto.getBody() != null) {
            post.setBody(dto.getBody());
        }
    }
}
