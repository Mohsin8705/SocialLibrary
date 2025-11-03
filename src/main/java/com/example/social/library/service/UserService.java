package com.example.social.library.service;

import com.example.social.library.entity.User;
import com.example.social.library.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public List<User>findAll(){
        return userRepository.findAll();
    }

    public User addNew (User use){
        return userRepository.save(use);

    }

    public ResponseEntity FindId(Long id){
       if(userRepository.existsById(id)){
           User use=userRepository.findById(id).orElseThrow(() ->
                   new RuntimeException("id not found"));

           return ResponseEntity.ok(use);
       }else{
           return ResponseEntity.status(400).body("Id not found");
       }
    }

    public ResponseEntity delete(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return ResponseEntity.status(200).body("Delete Successfully");
        } else {
            return ResponseEntity.status(400).body("Id Not Found");
        }
    }

        public ResponseEntity update(Long id, User obj){
            User use=userRepository.findById(id).orElseThrow(()->
                    new RuntimeException("Id Not Found"));

//            if(obj.getUserName()!=null){
//                use.setUserName(obj.getUserName());
//            }else{
//                return ResponseEntity.ofNullable("User Name Null");
//            }
//            if(obj.getPassword()!=null){
//                use.setPassword(obj.getPassword());
//            }else{
//                return ResponseEntity.ofNullable("Password is Null");
//            }
//            if(obj.getEmail()!=null){
//                use.setEmail(obj.getEmail());
//            }else{
//                return ResponseEntity.ofNullable("Email is Null");
//            }
            if(obj.getUserName()!=null) {
                use.setUserName(obj.getUserName());
            }
            if(obj.getPassword()!=null) {
                use.setPassword(obj.getPassword());
            }
            if(obj.getEmail()!=null) {
                use.setEmail(obj.getEmail());
            }

//            use.setUserName(obj.getUserName());
//            use.setPassword(obj.getPassword());
//            use.setEmail(obj.getEmail());
            userRepository.save(use);
            return ResponseEntity.status(200).body("Update Successfull");
        }


}
