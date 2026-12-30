package com.sanidhy.quillcms.controller;

import com.sanidhy.quillcms.dto.post.CreatePostDTO;
import com.sanidhy.quillcms.dto.post.PostResponseDTO;
import com.sanidhy.quillcms.dto.post.UpdatePostDTO;
import com.sanidhy.quillcms.dto.comment.CommentResponseDTO;

import com.sanidhy.quillcms.entity.User;
import com.sanidhy.quillcms.entity.Post;

import com.sanidhy.quillcms.mapper.PostMapper;
import com.sanidhy.quillcms.service.PostService;
import com.sanidhy.quillcms.service.UserService;
import com.sanidhy.quillcms.service.CommentService;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {
    private final PostService service;
    private final UserService userService;
    private final CommentService commentService;
    private final PostMapper postMapper;

    public PostController(PostService service, UserService userService, CommentService commentService, PostMapper postMapper) {
        this.service = service;
        this.userService = userService;
        this.commentService = commentService;
        this.postMapper = postMapper;
    }

    @PostMapping
    public PostResponseDTO createPost(Authentication authentication, @RequestBody CreatePostDTO dto) {
        String username = authentication.getName();
        User user = userService.getEntityByUsername(username);

        return service.createPost(user, dto);
    }

    @GetMapping
    public List<PostResponseDTO> retrieveAllPosts() {
        return service.getAllPosts();
    }

    @GetMapping("/{id}")
    public PostResponseDTO retrievePost(@PathVariable long id) {
        Post post = service.getPostEntityById(id);
        return postMapper.toResponseDTO(post);
    }

    @PatchMapping("/{id}")
    public PostResponseDTO editPost(@PathVariable long id, @RequestBody UpdatePostDTO dto, Authentication authentication) {
        if (service.verifyUserByPost(authentication, id)) {
            return service.editPost(id, dto);
        } else {
            throw new AccessDeniedException("You cannot edit someone else's post");
        }
    }

    @DeleteMapping("/{id}")
    public void deletePost(Authentication authentication, @PathVariable long id) {
        if (service.verifyUserByPost(authentication, id)) {
            service.deletePost(id);
        } else {
            throw new AccessDeniedException("You cannot delete someone else's post");
        }
    }

    @PostMapping("/{id}/like")
    public PostResponseDTO likePost(@PathVariable long id, Authentication authentication) {
        String username = authentication.getName();
        User user = userService.getEntityByUsername(username);

        return service.likePost(id, user);
    }

    @DeleteMapping("/{id}/like")
    public PostResponseDTO unlikePost(@PathVariable long id, Authentication authentication) {
        String username = authentication.getName();
        User user = userService.getEntityByUsername(username);

        return service.unlikePost(id, user);
    }

    @GetMapping("/{id}/comments")
    public List<CommentResponseDTO> retrieveCommentsByPost(@PathVariable long id) {
        return commentService.getCommentsByPostId(id);
    }
}
