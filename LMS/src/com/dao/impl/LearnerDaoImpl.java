package com.dao.impl;

import com.dao.LearnerDao;
import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.EnrolledCourseDto;
import com.model.Review;
import com.repository.AdminRepository;
import com.repository.LearnerRepository;
import com.dto.ReviewDto;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LearnerDaoImpl implements LearnerDao {
    AdminRepository adminRepository = new AdminRepository();
    LearnerRepository learnerRepository=new LearnerRepository();

    @Override
    public  void enrollLearner(int learnerId,int courseId,double amt,String coupon){
        learnerRepository.enrollLearner(learnerId,courseId,amt,coupon);
    }

    @Override
    public Map<String, List<CourseDto>> viewCoursesByInstructorV1() {
        List<CourseDto> listCourses = adminRepository.getCourseInfo();

        return listCourses.stream()
                .collect(Collectors.groupingBy(CourseDto::instructorName));
    }
    @Override
    public List<EnrolledCourseDto> viewEnrolledCourses(int learnerId) {
        List<EnrolledCourseDto> enrolledCourses=learnerRepository.getEnrolledCourses(learnerId);
        return enrolledCourses;
    }
    @Override
    public List<CourseInstructorStatDto> viewCoursesByInstructorV2() { // group by using SQL
        List<CourseInstructorStatDto> list =  adminRepository.getCourseInstructorStat();
        return list;
    }

    @Override
    public List<CourseDto> viewAllCoursesWithId(){
        List<CourseDto> listCourses = adminRepository.getCourseInfo();

        return listCourses;
    }
    @Override
    public void updateProfile(int learnerId, String name, String email,
                              String phone, String password) {

        learnerRepository.updateProfile(learnerId, name, email, phone, password);
    }

    @Override
    public List<ReviewDto> viewReviews(int productId) {
        List<ReviewDto> list =learnerRepository.viewReviews(productId);
        return list;
    }


}