package com.java.hibernate_app.prac.controller;

import com.java.hibernate_app.prac.dao.EmployeeDao;
import com.java.hibernate_app.prac.entity.Dept;
import com.java.hibernate_app.prac.entity.Emp;

public class Management {

    public static void main(String[] args) {

        System.out.println();

        System.out.println("employee management system:");

        Emp emp = new Emp();
        emp.setEmpName("Alice");
        emp.setSalary(55000.0);

        Dept dept = new Dept();
        dept.setDeptName("IT");
        dept.setLocation("Kolkata");

        emp.setdepartment(dept);
        dept.setemployee(emp);

        EmployeeDao empdao = new EmployeeDao();
        String msg = empdao.saveEmployee(emp);
        System.out.println(msg);

        System.out.println();

    }

}
