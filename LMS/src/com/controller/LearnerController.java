package com.controller;

import com.dao.LearnerDao;
import com.dao.impl.LearnerDaoImpl;
import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.EnrolledCourseDto;
import com.dto.ReviewDto;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class LearnerController {
    Scanner sc = new Scanner(System.in);
    LearnerDao learnerDao = new LearnerDaoImpl();

    public void process(int learnerId) {
        while(true){
            IO.println("--------------Learner Dashboard-----------");
            IO.println("1. to see all enrolled courses");
            IO.println("2. to enroll in a course");
            IO.println("3. View Courses by Instructor");
            IO.println("4. View Courses & Instructor Stat");
            IO.println("5. Update profile");
            IO.println("6.to view reviews");
            IO.println("0. Exit");
            IO.println("------------------------------------------");
            int input = sc.nextInt();
            if(input == 0) break;

            switch(input){
                case 1->{
//                    List<EnrolledCourseDto> list=learnerDao.viewEnrolledCourses();
                    List<EnrolledCourseDto> list = learnerDao.viewEnrolledCourses(learnerId);
                    IO.println("The courses you have enrolled in are as follows :");
                    if(list.isEmpty()) {
                        IO.println("You haven't enrolled in any courses yet.");
                    } else {
                        list.forEach(System.out::println);
                    }

                }
                case 2->{
                    //we need to send learner id,course id,amt paid and coupon as inputs
                    IO.println("Enter the amount paid :");
                    double amt=sc.nextDouble();
                    IO.println("Enter the coupon code:");
                    String coupon=sc.next();
                    // this is added to get the course id by asking the user cuz we need it in procedure

                    //view all courses method
                    List<CourseDto> list =learnerDao.viewAllCoursesWithId();
                    if(list.isEmpty()) {
                        IO.println("No courses available.");
                    } else {
                        list.forEach(System.out::println);
                    }

                    IO.println("Enter the course id  of the course you need to enroll in:");
                    int courseId=sc.nextInt();
//                    learnerDao.enrollLearner(learnerId,courseId,amt,coupon);
//                    IO.println("Enrolled Successfully");

                    try {
                        learnerDao.enrollLearner(learnerId, courseId, amt, coupon);
                        IO.println("Enrolled Successfully");
                    }
                    catch (RuntimeException e) {
                        IO.println("Enrollment failed: " + e.getMessage());
                    }
                }
                case 3->{
                    Map<String, List<CourseDto>> map = learnerDao.viewCoursesByInstructorV1();
                    for(String key :map.keySet()){
                        IO.println("Instructor: " + key.toUpperCase());
                        List<CourseDto> list = map.get(key);
                        IO.println("--courses taught by instructor " + key);
                        list.forEach(System.out :: println);
                    }}
                case 4->{
                        List<CourseInstructorStatDto> listDto = learnerDao.viewCoursesByInstructorV2();
                        listDto.forEach(System.out :: println);
                    }
                case 5 -> {
                    IO.println("Enter new name:");
                    String name = sc.next();
                    IO.println("Enter new email:");
                    String email = sc.next();
                    IO.println("Enter new phone:");
                    String phone = sc.next();
                    IO.println("Enter new password:");
                    String password = sc.next();
                    try {
                        learnerDao.updateProfile(learnerId, name, email, phone, password);
                        IO.println("Profile updated successfully!");
                    }
                    catch (RuntimeException e) {
                        IO.println("Profile update failed: " + e.getMessage());
                    }
                }
                case 6->{
                    IO.println("Enter product id:");
                    int productId=sc.nextInt();
                    List<ReviewDto> list=learnerDao.viewReviews(productId);
                    IO.println("The reviews for the product:");
                    list.forEach(System.out :: println);
                }

                default->{IO.println("Invalid input");}
            }
        }


    }
}