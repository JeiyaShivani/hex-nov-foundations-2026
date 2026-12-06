
package com.list.demo;

import com.utility.CourseUtility;

import java.util.List;

public class CourseDaoImpl implements CourseDAO{
    @Override
    public void displayAllCourses(List<Course> list) {
        list.forEach(System.out :: println);
        //displays the elements inside list
    }

    @Override
    public List<Course> sortCoursesByFee(List<Course> list, SortDir sortDirection) {
        list.sort(new CourseUtility(sortDirection));
        return list;
    }
}