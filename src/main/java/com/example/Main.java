package com.example;

import com.example.dao.CustomerDAO;
import com.example.entity.Customer;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter customer id: ");
        String cid = sc.nextLine();
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter email: ");
        String email = sc.nextLine();
        System.out.print("Enter phone: ");
        String phone = sc.nextLine();
        System.out.print("Enter dob (yyyy-mm-dd): ");
        LocalDate dob = LocalDate.parse(sc.nextLine());

        Customer customer = new Customer(cid, name, email, phone, dob);
        CustomerDAO dao = new CustomerDAO();
        dao.saveCustomer(customer);

        System.out.println("Customer saved successfully!");
    }
}