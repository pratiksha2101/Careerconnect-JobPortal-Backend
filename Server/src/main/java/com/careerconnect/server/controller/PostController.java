package com.careerconnect.server.controller;

import com.careerconnect.server.model.Post;
import com.careerconnect.server.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    @Autowired
    private PostService postService;

    @GetMapping("/feed")
    public List<Post> getFeed() {
        return postService.getFeed();
    }

    @PostMapping
    public Post createPost(@RequestParam Long authorId, @RequestParam String content) {
        return postService.createPost(authorId, content);
    }

    @PostMapping("/{postId}/like")
    public Post likePost(@PathVariable Long postId) {
        return postService.likePost(postId);
    }
}
