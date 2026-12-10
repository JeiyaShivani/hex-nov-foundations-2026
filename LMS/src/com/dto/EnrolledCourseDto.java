package com.dto;

public record EnrolledCourseDto(
        int id,
        String name,
        double fee,
        String instructorname
) {}
