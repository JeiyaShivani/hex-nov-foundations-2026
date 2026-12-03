package com.login.main;

import com.login.service.AuthService;

import java.util.Scanner;

public class LoginApp {

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        AuthService auth= new AuthService();

        while(true) {
            System.out.println("1.To login");
            System.out.println("2.To Signup as a learner");
            System.out.println("3.To reset password");
            System.out.println("0.Exit");

            int input = sc.nextInt();

            if(input == 0){  // exit scenario
                System.out.println("Exiting....");
                System.out.println("Good Bye");
                break; //this break is for exiting the while loop itself
            }

            switch (input){
//                case 0 -> {
//                    System.out.println("Exiting");
//                    System.out.println("GOOD BYE!");
//                }

                case 1 -> {
                    System.out.println("Enter username :");
                    String username=sc.next();
                    System.out.println("Enter password :");
                    String password=sc.next();
                    boolean isValid = auth.processLogin(username,password);

                    if(isValid){
                        System.out.println("Welcome "+ username+"!!");
                        break;
                    }
                    else{
                        System.out.println("Invalid credentials.Please try again.");
                        break;
                    }

                }

                case 2 -> {
                    System.out.println("Signup comes here");
                    break;
                }
                case 3 -> {
                    System.out.println("Reset pwd");
                    break;
                }

                default ->{
                    System.out.println("Invalid option");
                    break;
                }
            }
        }

        sc.close();
    }
}
