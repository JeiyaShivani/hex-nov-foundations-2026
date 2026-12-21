package com.controller;

import com.dao.InstructorDao;
import com.dao.impl.InstructorDaoImpl;
import com.dto.CourseDto;

import java.util.List;
import java.util.Scanner;

public class InstructorController {

    Scanner sc = new Scanner(System.in);
    InstructorDao instructorDao = new InstructorDaoImpl();

    public void process(int instructorId) {
        while (true) {
            IO.println("--------------Instructor Dashboard-----------");
            IO.println("1 to see courses");
            IO.println("2 to edit profile (email and contact)");

            int input = sc.nextInt();
            if (input == 0)
                break;

            switch (input) {

                case 1 -> {
                    List<CourseDto> list=instructorDao.viewCourses(instructorId);

                    list.forEach(course ->
                            System.out.println(course.courseName())
                    );
                }
                case 2->{
                    //do it
                    IO.println("Enter new email:");
                    String email=sc.next();
                    IO.println("Enter contact:");
                    String contact=sc.next();
                    instructorDao.updateDetails(email,contact,instructorId);
                }
            }
        }
    }
}
