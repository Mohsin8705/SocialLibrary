package com.example.social.library.response;

import com.example.social.library.entity.Post;
import com.example.social.library.entity.User;
import com.example.social.library.request.PostRequest;

import java.time.LocalDate;

public class PostResponse {
    private Long postId;
    private String content;
    private LocalDate postedAt;
    private UserResponse author;

    public PostResponse(Post obj) {
        this.postId = obj.getPostId();
        this.content = obj.getContent();
        this.postedAt = obj.getPostedAt();
        this.author = new UserResponse(obj.getAuthor());
    }

    public Long getPostId() {
        return postId;
    }

    public void setPostId(Long postId) {
        this.postId = postId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDate getPostedAt() {
        return postedAt;
    }

    public void setPostedAt(LocalDate postedAt) {
        this.postedAt = postedAt;
    }

    public UserResponse getAuthor() {
        return author;
    }

    public void setAuthor(UserResponse author) {
        this.author = author;
    }
}
