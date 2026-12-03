package com.oops.entity;
// we are giving controlled access to objects through getters and setters
//each customer in a bank,who has a policy ,that buys the product are all objects
public class Customer {
    private long id; // instance variable
    private String name;
    private int age;
    private static double discount;

    public long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }

    public void setId(long id) { //local variable
        this.id = id; //instance = local
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public static double getDiscount() {
        return discount;
    }

    public static void setDiscount(double discount) {
        Customer.discount = discount;
    }
}

