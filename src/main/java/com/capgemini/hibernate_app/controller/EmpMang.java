package com.capgemini.hibernate_app.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.capgemini.hibernate_app.dao.EmployeeDao;
import com.capgemini.hibernate_app.entity.Address;
import com.capgemini.hibernate_app.entity.Employee;

public class EmpMang {

    public static void main(String[] args) {

        System.out.println();

        Employee e1 = new Employee();
        Address a1 = new Address();

        e1.setEmpname("John Doe");
        e1.setEmail("john.doe@example.com");
        e1.setPassword("pass123");
        e1.setDateofbirth(LocalDate.of(1990, 5, 20));
        e1.setGender("Male");
        e1.setSalary(50000);
        e1.setPhone(9876543210L);

        a1.setCity("Kolkata");
        a1.setCountry("India");
        a1.setState("West Bengal");
        a1.setStreet("Action Area");

        e1.setAddress(a1);
        a1.setEmployee(e1);

        EmployeeDao empdao = new EmployeeDao();
        String msg = empdao.saveEmployee(e1);
        System.out.println("msg:" + msg);

        System.out.println();

        // Employee 2
        Employee e2 = new Employee();
        Address a2 = new Address();
        e2.setEmpname("Alice Smith");
        e2.setEmail("alice.smith@example.com");
        e2.setPassword("alice123");
        e2.setDateofbirth(LocalDate.of(1988, 3, 14));
        e2.setGender("Female");
        e2.setSalary(60000);
        e2.setPhone(9123456780L);

        a2.setCity("Mumbai");
        a2.setCountry("India");
        a2.setState("Maharashtra");
        a2.setStreet("Andheri East");

        e2.setAddress(a2);
        a2.setEmployee(e2);

        // Employee 3
        Employee e3 = new Employee();
        Address a3 = new Address();
        e3.setEmpname("Bob Johnson");
        e3.setEmail("bob.johnson@example.com");
        e3.setPassword("bob123");
        e3.setDateofbirth(LocalDate.of(1992, 7, 9));
        e3.setGender("Male");
        e3.setSalary(55000);
        e3.setPhone(9988776655L);

        a3.setCity("Chennai");
        a3.setCountry("India");
        a3.setState("Tamil Nadu");
        a3.setStreet("T Nagar");

        e3.setAddress(a3);
        a3.setEmployee(e3);

        // Employee 4
        Employee e4 = new Employee();
        Address a4 = new Address();
        e4.setEmpname("Carol Lee");
        e4.setEmail("carol.lee@example.com");
        e4.setPassword("carol123");
        e4.setDateofbirth(LocalDate.of(1995, 11, 2));
        e4.setGender("Female");
        e4.setSalary(52000);
        e4.setPhone(9876512340L);

        a4.setCity("Bengaluru");
        a4.setCountry("India");
        a4.setState("Karnataka");
        a4.setStreet("MG Road");

        e4.setAddress(a4);
        a4.setEmployee(e4);

        // Employee 5
        Employee e5 = new Employee();
        Address a5 = new Address();
        e5.setEmpname("David Kim");
        e5.setEmail("david.kim@example.com");
        e5.setPassword("david123");
        e5.setDateofbirth(LocalDate.of(1991, 1, 25));
        e5.setGender("Male");
        e5.setSalary(58000);
        e5.setPhone(9765432109L);

        a5.setCity("Pune");
        a5.setCountry("India");
        a5.setState("Maharashtra");
        a5.setStreet("Kalyani Nagar");

        e5.setAddress(a5);
        a5.setEmployee(e5);

        // Employee 6
        Employee e6 = new Employee();
        Address a6 = new Address();
        e6.setEmpname("Eva Martinez");
        e6.setEmail("eva.martinez@example.com");
        e6.setPassword("eva123");
        e6.setDateofbirth(LocalDate.of(1989, 9, 18));
        e6.setGender("Female");
        e6.setSalary(61000);
        e6.setPhone(9988223344L);

        a6.setCity("Hyderabad");
        a6.setCountry("India");
        a6.setState("Telangana");
        a6.setStreet("Banjara Hills");

        e6.setAddress(a6);
        a6.setEmployee(e6);

        List<Employee> emplist = new ArrayList<>(
                List.of(e2, e3, e4, e5, e6));

        empdao.saveAllEmployees(emplist);

        System.out.println();

    }

}
