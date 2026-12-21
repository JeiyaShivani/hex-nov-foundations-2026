package com.dao;


import com.dto.CourseDto;

import java.util.List;

public interface InstructorDao {

    List<CourseDto> viewCourses(int instructorID);

    void updateDetails(String email, String contact,int instructorId);
}
