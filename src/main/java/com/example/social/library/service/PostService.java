package com.example.social.library.service;

import com.example.social.library.entity.Post;
import com.example.social.library.entity.User;
import com.example.social.library.repository.PostRepository;
import com.example.social.library.repository.UserRepository;
import com.example.social.library.request.PostRequest;
import com.example.social.library.request.UserRequest;
import com.example.social.library.response.PostResponse;
import com.example.social.library.response.UserResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype .Service;

import java.util.List;

@Service
public class PostService {
    private PostRepository postRepository;
    private UserRepository userRepository;
    @Autowired
    public PostService(PostRepository thePostRepository,
                       UserRepository theUserRepository){
        postRepository = thePostRepository;
        userRepository = theUserRepository;
    }


    public List<Post> findAll(){
        return postRepository.findAll();
    }

    public void addNew(PostRequest postRequest){
        Post obj= new Post();
        User userObj=userRepository.findById(postRequest.getAuthor()).orElseThrow(()->
                 new RuntimeException("Id Not Found"));
        obj.setContent(postRequest.getContent());
        obj.setAuthor(userObj);
        obj.setPostedAt(postRequest.getPostedAt());
//        PostResponse res=new PostResponse(postRequest);

        postRepository.save(obj);
       
    }

    public PostResponse findId(Long id) {

            return new PostResponse(postRepository.findById(id).orElseThrow(() ->
                    new RuntimeException("Error")));
    }

    public ResponseEntity  update(Long id, PostRequest post){
        Post thePost=postRepository.findById(id).orElseThrow(()->
                new RuntimeException("Error"));
        if(post.getContent()!=null){
            thePost.setContent(post.getContent());

        }

        if(post.getPostedAt()!=null){
            thePost.setPostedAt(post.getPostedAt());

        }
        if(post.getAuthor()!=null){
            User obj= userRepository.findById(post.getAuthor()).orElseThrow(()->
                    new RuntimeException("Error"));
            thePost.setAuthor(obj);
        }
//        thePost.setContent(post.getContent());
//        thePost.setPostedAt(post.getPostedAt());
//        if(post.getAuthor() != null){
//            thePost.setAuthor(post.getAuthor());
//        }
        postRepository.save(thePost);
        return ResponseEntity.status(200).body("Susscufull");
    }

    public ResponseEntity delete(Long id){
        if(postRepository.existsById(id)){
            postRepository.deleteById(id);
            return ResponseEntity.status(200).body("Delete Susscufull");
        }else{
            return ResponseEntity.status(400).body("Id Not Found");
        }
    }

}
