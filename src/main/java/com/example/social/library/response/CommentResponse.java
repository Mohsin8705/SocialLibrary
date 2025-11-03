package com.example.social.library.response;

import com.example.social.library.entity.Comment;

import java.time.LocalDateTime;

public class CommentResponse {

    private  Long commentId;
    private String commentString;
    private PostResponse postId;
    private LocalDateTime commentedAt;

    public CommentResponse(Comment comtObj) {
        this.commentId = comtObj.getCommentId();
        this.commentString = comtObj.getCommentString();
        this.postId = new PostResponse(comtObj.getPostId());
        this.commentedAt = comtObj.getCommentedAt();
    }

    public Long getCommentId() {
        return commentId;
    }

    public void setCommentId(Long commentId) {
        this.commentId = commentId;
    }

    public String getCommentString() {
        return commentString;
    }

    public void setCommentString(String commentString) {
        this.commentString = commentString;
    }

    public PostResponse getPostId() {
        return postId;
    }

    public void setPostId(PostResponse postId) {
        this.postId = postId;
    }

    public LocalDateTime getCommentedAt() {
        return commentedAt;
    }

    public void setCommentedAt(LocalDateTime commentedAt) {
        this.commentedAt = commentedAt;
    }
}
