package com.oops;

import com.oops.entity.Customer;

import static com.oops.entity.Customer.getDiscount;
import static com.oops.entity.Customer.setDiscount;

public class App {
    static void main(){
        Customer customer1 = new Customer();
        Customer customer2 = new Customer();
        System.out.println(customer1.getId()); //0
        System.out.println(customer2.getId()); //0

        //setting the ids using setter
        customer1.setId(1);
        customer2.setId(2);
        System.out.println(customer1.getId()); //0
        System.out.println(customer2.getId()); //0

        Customer customer3 = customer1;
        System.out.println(customer3.getId()); //1

        customer3.setId(3);
        System.out.println(customer1.getId()); //3
        Customer customer4 = null;
        //   System.out.println(customer4.getId());  gives NPE

        System.out.println(getDiscount()); // 0.0
        setDiscount(2);
        System.out.println(getDiscount()); //2.0

    }
}