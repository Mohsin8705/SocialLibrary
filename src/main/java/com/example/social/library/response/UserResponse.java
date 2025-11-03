package com.example.social.library.response;

import com.example.social.library.entity.User;
import com.example.social.library.request.UserRequest;

public class UserResponse {

    private Long userId;
    private String userName;
    private String email;

   public UserResponse(User userObj){
       this.userId = userObj.getUserId();
       this.userName = userObj.getUserName();
       this.email = userObj.getEmail();

   }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
