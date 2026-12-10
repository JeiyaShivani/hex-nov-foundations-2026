package com.controller;

import com.dao.LearnerDao;
import com.dao.impl.LearnerDaoImpl;
import com.dto.CourseDto;
import com.dto.EnrolledCourseDto;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class LearnerController {
    Scanner sc = new Scanner(System.in);
    LearnerDao learnerDao = new LearnerDaoImpl();

    public void process(int learnerId) {
        while(true){
            IO.println("--------------Learner Dashboard-----------");
            IO.println("1 to see all enrolled courses");
            IO.println("2 to enroll in a course");
            IO.println("3. View Courses by Instructor");
            IO.println("0. Exit");
            IO.println("------------------------------------------");
            int input = sc.nextInt();
            if(input == 0) break;

            switch(input){
                case 1->{
//                    List<EnrolledCourseDto> list=learnerDao.viewEnrolledCourses();
                    List<EnrolledCourseDto> list =
                            learnerDao.viewEnrolledCourses(learnerId);
                    IO.println("The courses you have enrolled in are as follows :");
                    if(list.isEmpty()) {
                        IO.println("You haven't enrolled in any courses yet.");
                    } else {
                        list.forEach(System.out::println);
                    }

                }
                case 2->{}
                case 3->{
                    Map<String, List<CourseDto>> map = learnerDao.viewCoursesByInstructorV1();
                    for(String key :map.keySet()){
                        IO.println("Instructor: " + key.toUpperCase());
                        List<CourseDto> list = map.get(key);
                        IO.println("--courses taught by instructor " + key);
                        list.forEach(System.out :: println);
                    }
                }
                default->{IO.println("Invalid input");}
            }
        }


    }
}