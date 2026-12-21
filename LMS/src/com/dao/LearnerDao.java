package com.dao;

import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.EnrolledCourseDto;
import com.dto.ReviewDto;

import java.util.List;
import java.util.Map;

public interface LearnerDao {
    Map<String, List<CourseDto>> viewCoursesByInstructorV1();

    List<EnrolledCourseDto> viewEnrolledCourses(int learnerId);
    List<CourseInstructorStatDto> viewCoursesByInstructorV2();
    void enrollLearner(int learnerId,int courseId,double amt,String coupon);

    List<CourseDto>  viewAllCoursesWithId();


    void updateProfile(int learnerId, String name, String email, String phone, String password);

    List<ReviewDto> viewReviews(int productId);


}