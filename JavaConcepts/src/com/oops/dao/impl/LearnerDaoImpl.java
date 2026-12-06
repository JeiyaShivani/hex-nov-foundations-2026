package com.oops.dao.impl;

import com.oops.dao.LearnerDao;
import com.oops.entity.Learner;

import java.util.List;

public class LearnerDaoImpl extends LearnerDao {
    @Override
    public Learner getLearnerDetailsByUsername(String username) {
        return null;
    }

    @Override
    public List<?> allCoursesEnrolledByLearner(long learnerId) {
        return List.of();
    }
    }