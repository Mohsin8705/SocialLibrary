package com.example.social.library.controller;

import com.example.social.library.request.CommentRequest;
import com.example.social.library.response.CommentResponse;
import com.example.social.library.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comment")
public class CommentController {
    @Autowired
    private CommentService commentService;

    @GetMapping
    public List<CommentResponse> findAll(){
        return commentService.findAll();
    }

    @PostMapping
    public void save(@RequestBody CommentRequest commentRequest) {
         commentService.addNew(commentRequest);
    }

    @GetMapping("/{id}")
    public CommentResponse findId(@PathVariable Long id){
        return commentService.findId(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity update (@PathVariable Long id, @RequestBody CommentRequest comt){
        return  commentService.update(id,comt);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete (@PathVariable Long id){
        return commentService.delete(id);
    }
//    Integer a=10;//autoboxing
//    int b=a;//unboxing
}


