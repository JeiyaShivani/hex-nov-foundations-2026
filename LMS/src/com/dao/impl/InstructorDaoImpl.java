package com.dao.impl;

import com.dao.InstructorDao;
import com.dto.CourseDto;
import com.repository.AdminRepository;
import com.repository.InstructorRepository;

import java.util.List;


public class InstructorDaoImpl implements InstructorDao {

    AdminRepository adminRepository=new AdminRepository();
    InstructorRepository instructorRepository=new InstructorRepository();

    @Override
    public List<CourseDto> viewCourses(int instructorId){

        List<CourseDto> list=adminRepository.getCourseInfo();


        return list.stream()
                .filter(course -> course.instructorId()==instructorId)
                .toList();
    }
    @Override
    public void updateDetails(String email,String contact,int instructorId){
        instructorRepository.updateDetails(email,contact,instructorId);
    }
}
