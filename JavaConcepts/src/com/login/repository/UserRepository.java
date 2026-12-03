package com.login.repository;
import com.login.entity.User;
import com.login.enums.Role;

public class UserRepository {

    public User[] getAllUsers(){
        User u1 =new User(1,"Steve","steve@123",Role.LEARNER,true);
        User u2 =new User(2,"Eleven","eleven@123",Role.LEARNER,false);
        User u3 =new User(3,"Bob","bob@123",Role.INSTRUCTOR,true);

        User[] usersArray = new User[]{u1,u2,u3};
        return usersArray;

    }
}
