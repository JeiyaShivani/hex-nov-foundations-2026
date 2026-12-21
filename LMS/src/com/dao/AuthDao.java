package com.dao;
import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.model.Learner;

public interface AuthDao {
    Role login(String username, String password) throws InvalidCredentialsException;
    void signUp(Learner learner);
    int getLearnerId(String username);

    int getInstructorId(String username);
}
//if the method does not give you what u require,throw the exception

