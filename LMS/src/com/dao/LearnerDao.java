package com.dao;

import com.dto.CourseDto;
import com.dto.EnrolledCourseDto;

import java.util.List;
import java.util.Map;

public interface LearnerDao {
    Map<String, List<CourseDto>> viewCoursesByInstructorV1();

    List<EnrolledCourseDto> viewEnrolledCourses(int learnerId);
}