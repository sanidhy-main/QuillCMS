package com.sanidhy.quillcms.controller;

import com.sanidhy.quillcms.dto.comment.CreateCommentDTO;
import com.sanidhy.quillcms.dto.post.PostResponseDTO;
import com.sanidhy.quillcms.entity.Post;
import com.sanidhy.quillcms.entity.User;
import com.sanidhy.quillcms.service.CommentService;
import com.sanidhy.quillcms.service.PostService;
import com.sanidhy.quillcms.service.UserService;
import com.sanidhy.quillcms.mapper.PostMapper;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.sanidhy.quillcms.dto.comment.CommentResponseDTO;
import com.sanidhy.quillcms.dto.comment.UpdateCommentDTO;
import org.springframework.security.core.Authentication;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CommentController {
    private final PostService postService;
    private final UserService userService;
    private final CommentService commentService;

    public CommentController(UserService userService, CommentService commentService, PostService postService) {
        this.userService = userService;
        this.commentService = commentService;
        this.postService = postService;
    }

    @PostMapping("/posts/{postId}/comments")
    public CommentResponseDTO commentOnPost(Authentication authentication, @PathVariable long postId, @RequestBody CreateCommentDTO dto) {
        String username = authentication.getName();
        User user = userService.getEntityByUsername(username);

        PostResponseDTO postResponse = postService.getPostById(postId);
        PostMapper postMapper = new PostMapper();
        Post post = postMapper.toEntity(postResponse);

        return commentService.commentOnPost(post, user, dto);
    }

    @PostMapping("/comments/{id}/replies")
    public CommentResponseDTO replyToComment(Authentication authentication, @PathVariable long id, @RequestBody CreateCommentDTO dto) {
        String username = authentication.getName();
        User user = userService.getEntityByUsername(username);

        return commentService.replyToComment(id, user, dto);
    }

    @GetMapping("/comments/{id}")
    public CommentResponseDTO getCommentById(@PathVariable long id) {
        return commentService.getCommentById(id);
    }

    @PatchMapping("/comments/{id}")
    public CommentResponseDTO editComment(Authentication authentication, @PathVariable long id, @RequestBody UpdateCommentDTO dto) {
        String username = authentication.getName();
        User user = userService.getEntityByUsername(username);

        return commentService.editComment(id, dto, user);
    }

    @DeleteMapping("/comments/{id}")
    public void deleteComment(Authentication authentication, @PathVariable long id) {
        String username = authentication.getName();
        User user = userService.getEntityByUsername(username);

        commentService.deleteComment(id, user);
    }

    @PutMapping("/comments/{id}/like")
    public void likeComment(Authentication authentication, @PathVariable long id) {
        String username = authentication.getName();
        User user = userService.getEntityByUsername(username);

        commentService.likeComment(id, user);
    }

    @DeleteMapping("/comments/{id}/like")
    public void unlikeComment(Authentication authentication, @PathVariable long id) {
        String username = authentication.getName();
        User user = userService.getEntityByUsername(username);

        commentService.unlikeComment(id, user);
    }

    @GetMapping("/comments/{id}/replies")
    public List<CommentResponseDTO> retrieveReplies(@PathVariable long id) {
        return commentService.getReplies(id);
    }
}
