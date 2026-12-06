package com.list.demo;

import java.util.List;

public class Main {
    void main(){
        CourseRepository courseRepository = new CourseRepository();
        CourseDAO courseDao = new CourseDaoImpl(); //polymorphic
        System.out.println("--------------All Courses-----------------");
        courseDao.displayAllCourses(courseRepository.getAllCourses());
        System.out.println("-----------Sorted Courses by FEE ASC--------");
        List<Course> listSortedAsc = courseDao.sortCoursesByFee(courseRepository.getAllCourses(), SortDir.ASC);
        courseDao.displayAllCourses(listSortedAsc);
        System.out.println("-----------Sorted Courses by FEE DESC--------");
        List<Course> listSortedDesc = courseDao.sortCoursesByFee(courseRepository.getAllCourses(),SortDir.DESC);
        courseDao.displayAllCourses(listSortedDesc);
        System.out.println("-----------------------------------------------");
    }
}