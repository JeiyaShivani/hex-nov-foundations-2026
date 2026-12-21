package com.dao.impl;

import com.dao.AuthDao;
import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.model.Learner;
import com.repository.AuthRepository;
import com.repository.InstructorRepository;
import com.repository.LearnerRepository;

import java.sql.SQLException;

public class AuthDaoImpl implements AuthDao {

    AuthRepository authRepository = new AuthRepository();

    InstructorRepository instructorRepository = new InstructorRepository();

    LearnerRepository learnerRepository = new LearnerRepository();

    @Override
    public int getLearnerId(String username) {
        return learnerRepository.getLearnerId(username);
    }

    @Override
    public int getInstructorId(String username) {
        return instructorRepository.getInstructorId(username);
    }


    @Override
    public Role login(String username, String password) throws InvalidCredentialsException {
        Role role = authRepository.login(username, password);
        return role;
    }

    public void signUp(Learner learner){
        try {
            authRepository.signUp(learner);
        } catch (SQLException e) {
            IO.println("Problem in signing up, contact admin");
        }
    }
}