package com.example.social.library.service;

import com.example.social.library.entity.Comment;
import com.example.social.library.entity.Post;
import com.example.social.library.entity.User;
import com.example.social.library.repository.CommentRepository;
import com.example.social.library.repository.PostRepository;
import com.example.social.library.repository.UserRepository;
import com.example.social.library.request.CommentRequest;
import com.example.social.library.response.CommentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class  CommentService {

    private CommentRepository commentRepository;
    private PostRepository postRepository;
    private UserRepository userRepository;

    @Autowired
    public CommentService(CommentRepository theCommentRepository,
                          PostRepository thePostRepository,
                          UserRepository theUserRepository) {
        commentRepository = theCommentRepository;
        postRepository = thePostRepository;
        userRepository = theUserRepository;
    }


    public List<CommentResponse> findAll() {
       List<Comment>all=commentRepository.findAll();

       List<CommentResponse> responses=new ArrayList<>();

       for(Comment list:all){
           CommentResponse commentResponse=new CommentResponse(list);
           responses.add(commentResponse);
       }
       return responses;



//        List<CommentResponse> list = all.stream().map(CommentResponse::new).toList();


    }


    public void addNew(CommentRequest commentRequest) {
        Comment comtObj = new Comment();
        Post postObj = postRepository.findById(commentRequest.getPostId()).orElseThrow(() ->
                new RuntimeException("Id Not Found"));
        comtObj.setCommentString(commentRequest.getCommentString());
        comtObj.setCommentedAt(commentRequest.getCommentedAt());
        comtObj.setAuthor(comtObj.getAuthor());
        comtObj.setPostId(postObj);
        commentRepository.save(comtObj);


    }

    public CommentResponse findId(Long id) {
        return new CommentResponse(commentRepository.findById(id).orElseThrow(()
                -> new RuntimeException("Error")));


    }

    public ResponseEntity update(Long id, CommentRequest comt) {
        Comment theComt = commentRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Error"));

        if (comt.getCommentString() != null) {
            theComt.setCommentString(comt.getCommentString());
        }
        if (comt.getPostId() != null) {
            Post post = postRepository.findById(comt.getPostId()).orElseThrow(() ->
                    new RuntimeException("Error"));
            theComt.setPostId(post);
        }

        if (comt.getAuthor() != null) {
            User use = userRepository.findById(comt.getAuthor()).orElseThrow(() ->
                    new RuntimeException("Error"));
            theComt.setAuthor(use);
        }

        if (comt.getCommentedAt() != null) {
            theComt.setCommentedAt(comt.getCommentedAt());
        }
        commentRepository.save(theComt);
        return ResponseEntity.status(200).body("Update Susccsfull");
    }

    public ResponseEntity delete(Long id) {
        if (commentRepository.existsById(id)) {
            commentRepository.deleteById(id);
            return ResponseEntity.status(200).body("Delete Susccfull");
        } else {
            return ResponseEntity.status(400).body("Id Not Found");
        }
    }

}
