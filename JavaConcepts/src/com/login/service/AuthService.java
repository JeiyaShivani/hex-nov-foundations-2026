package com.login.service;

import com.login.repository.UserRepository;
import com.login.entity.User;

public class AuthService {
   //needs to access user repo to get all the info about user

    //good practice to create objects out of the methods

    UserRepository userRepository=new UserRepository();

    public boolean processLogin(String username,String password){

        //fetch all users from user repo
        User[] users = userRepository.getAllUsers();

        for(User user: users){
            if(user.getUsername().equals(username) && user.getPassword().equals(password)){
                return true;
            }
        }
        return false;
    }

}
