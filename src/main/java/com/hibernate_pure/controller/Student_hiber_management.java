package com.hibernate_pure.controller;

import com.hibernate_pure.dao.Student_Dao;
import com.hibernate_pure.entity.Student_hiber;

public class Student_hiber_management {

    public static void main(String[] args) {

        System.out.println();

        Student_hiber s1 = new Student_hiber();

        s1.setName("Rahul");
        s1.setAge(21);
        s1.setCourse("Java");

        Student_Dao student_Dao = new Student_Dao();
        String msg = student_Dao.addStudent(s1);

        System.out.println("msg:" + msg);

        System.out.println();

    }

}
