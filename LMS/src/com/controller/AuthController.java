package com.controller;

import java.util.List;
import java.util.Scanner;

import com.dao.impl.AuthDaoImpl;
import com.dto.CourseDto;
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

    public void displayMenu(){
        IO.println("----------LOGIN MENU------------");
        IO.println("1.To Login");
        IO.println("2.To SignUp");
        IO.println("0.To Exit");
    }

    public void login(){
        IO.println("Username : ");
        String username = sc.next();
        IO.println("Password : ");
        String password = sc.next();
        try{
            Role role = authDao.login(username,password);
            IO.println("Welcome " + username+"!");
            switch(role){
                case Role.LEARNER -> {
                    int learnerId = authDao.getLearnerId(username);
                    learnerController.process(learnerId);
                }
                case Role.INSTRUCTOR -> {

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
                                // do something
                            }
                            case 5->{
                                List<CourseDto> list = adminController.getCourseInfoByDepartment();
                                list.forEach(System.out :: println);
                            }
                            case 6->{
                                List<CourseDto> list = adminController.getCourseInfoWithSorting();
                                list.forEach(System.out :: println);
                            }
                            default -> {
                                IO.println("Invalid input.Please try again.");
                            }
                        }
                    }
                }
            }

//            IO.println("Menu of " + role + " will be displayed");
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
