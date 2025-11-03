package com.example.social.library.request;

import com.example.social.library.entity.Post;
import jakarta.persistence.ManyToOne;

import java.time.LocalDateTime;

public class CommentRequest {

    private String commentString;
    private Long postId;
    private Long Author;
    private LocalDateTime commentedAt;


    public String getCommentString() {
        return commentString;
    }

    public void setCommentString(String commentString) {
        this.commentString = commentString;
    }

    public Long getPostId() {
        return postId;
    }

    public void setPostId(Long postId) {
        this.postId = postId;
    }

    public Long getAuthor() {
        return Author;
    }

    public void setAuthor(Long author) {
        Author = author;
    }

    public LocalDateTime getCommentedAt() {
        return commentedAt;
    }

    public void setCommentedAt(LocalDateTime commentedAt) {
        this.commentedAt = commentedAt;
    }
}