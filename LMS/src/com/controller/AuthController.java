package com.controller;

import java.util.List;
import java.util.Scanner;

import com.dao.AdminDao;
import com.dao.impl.AdminDaoImpl;
import com.dao.impl.AuthDaoImpl;
import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.enums.Role;
import com.exception.InvalidCredentialsException;
import com.dao.AuthDao;
import com.model.Contact;
import com.model.Learner;
import com.model.User;

import java.util.Scanner;

public class AuthController {

    AuthDao authDao=new AuthDaoImpl();
    Scanner sc= new Scanner(System.in);
    AdminController adminController = new AdminController();
    LearnerController learnerController = new LearnerController();
    InstructorController instructorController=new InstructorController();

    public void displayMenu(){
        IO.println("----------LOGIN MENU------------");
        IO.println("1.To Login");
        IO.println("2.To SignUp");
        IO.println("0.To Exit");
    }

    public void login(){
        IO.println("Username : ");
        // i used next() earlier but then it will read till the whitespace and reads balance as pwd so use nextLine
        String username = sc.nextLine();
        IO.println("Password : ");
        String password = sc.next();
        try{
            Role role = authDao.login(username,password);
            AdminDao adminDao=new AdminDaoImpl();
            IO.println("Welcome " + username+"!");
            switch(role){
                case Role.LEARNER -> {
                    //here we have a method to get the learner id and then
                    // passing it to the process method to be used by  view enrolled courses function
                    int learnerId = authDao.getLearnerId(username);
                    learnerController.process(learnerId);
                }
                case Role.INSTRUCTOR -> {
                    //we need to get the instructor id
                    int instructorId=authDao.getInstructorId(username);
                    instructorController.process(instructorId);



                }
                case Role.ADMIN -> {
                    while(true){
                        adminController.displayMenu();
                        int input = sc.nextInt();
                        if(input == 0)
                            break;
                        switch(input){
                            case 1 ->{
                                // instructor signup
                                adminController.instructorSignUp();
//                                break;

                            }
                            case 2 ->{
                                List<CourseDto> list =  adminController.getCoursesInfo();
                                list.forEach(System.out :: println);
//                                break;
                            }
                            case 3->{
                                List<LearnerDto> list =  adminController.getLearnerInfo();
                                list.forEach(System.out :: println);
                            }
                            case 4->{

                                List<InstructorDto> list=adminController.getInstructorInfo();
                                list.forEach(System.out :: println);
                            }
                            case 5->{
                                List<CourseDto> list = adminController.getCourseInfoByDepartment();
                                list.forEach(System.out :: println);
                            }
                            case 6->{
                                List<CourseDto> list = adminController.getCourseInfoWithSorting();
                                list.forEach(System.out :: println);
                            }
                            case 7 -> {

                                //deletion logic to be implemented

                                IO.println("Enter learner ID to delete:");
                                int learnerId = sc.nextInt();


                            }
                            default -> {
                                IO.println("Invalid input.Please try again.");
                            }
                        }
                    }
                }
            }

        }
        catch(InvalidCredentialsException e){
            IO.println(e.getMessage());
        }
    }

    public void signUp(){
        IO.println("Enter name: ");
        String name = sc.nextLine();
        IO.println("Enter username: ");
        String username = sc.nextLine();
        IO.println("Enter password: ");
        String password = sc.nextLine();
        IO.println("Enter primary contact: ");
        String phone = sc.nextLine();
        IO.println("Enter main email: ");
        String email = sc.nextLine();

        // this is learner signup so people signing up via this will be learrner only so we are kind of hardcoding it

        User user =new User(username,password,Role.LEARNER,true);

        // get the details and we are creating the objects
        Contact contact = new Contact();
        contact.setPrimaryContact(phone);
        contact.setPrimaryEmail(email);

        Learner learner = new Learner();
        learner.setName(name);
        learner.setUser(user);
        learner.setContact(contact);
    }
}
