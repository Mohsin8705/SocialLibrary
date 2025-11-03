package com.example.social.library.controller;

import com.example.social.library.entity.Post;
import com.example.social.library.request.PostRequest;
import com.example.social.library.response.PostResponse;
import com.example.social.library.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/post")
public class PostController {
    @Autowired
    private PostService postService;

    @GetMapping
    public List<Post>findAll(){
        return postService.findAll();
    }

    @PostMapping
    public void addNew(@RequestBody PostRequest postRequest){
         postService.addNew(postRequest);
    }

    @GetMapping("/{id}")
    public PostResponse findById(@PathVariable Long id){
        return postService.findId(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity update (@PathVariable Long id,@RequestBody PostRequest post){
        return postService.update(id,post);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id){
        return postService.delete(id);
    }
}
