package com.oops.dao;

import com.oops.entity.Learner;

import java.util.List;

public abstract class LearnerDao {
    public abstract Learner getLearnerDetailsByUsername(String username);
    public abstract List<?> allCoursesEnrolledByLearner(long learnerId);

    public long countCoursesEnrolled(long learnerId){
        System.out.println("countCoursesEnrolled logic goes here..");
        return 2;
    }
}
/*
by default the methods of interface are public and abstract
? - wildcard operator,to use when udk know the type yet.
 */