package com.list.demo;

import java.util.List;

public interface CourseDAO {
    void displayAllCourses(List<Course> list);
    List<Course> sortCoursesByFee(List<Course> list, SortDir sortDirection);
}