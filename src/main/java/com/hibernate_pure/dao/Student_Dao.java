package com.hibernate_pure.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.hibernate_pure.entity.Student_hiber;

public class Student_Dao {

    SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();

    public String addStudent(Student_hiber student_hiber) {

        Session session = sessionFactory.openSession();
        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();

            session.save(student_hiber);
            transaction.commit();

            return "student data added successfully...";

        }

        catch (Exception e) {

            transaction.rollback();
            return "failed to add data";

        }

        finally {
            session.close();
        }
    }

    public void getStudentById(int id) {
        Session session = sessionFactory.openSession();

        Student_hiber student_hiber = session.get(Student_hiber.class, id);

        if (student_hiber != null) {
            System.out.println(student_hiber);
            session.close();
        }

        else {
            session.close();
            System.out.println("student not found...");
        }

    }

    public void getAllStudents() {

    }

    public String updateStudent(int id, int age) {

        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Student_hiber student_hiber = session.get(Student_hiber.class, id);

        if (student_hiber != null) {
            student_hiber.setAge(age);
            session.update(student_hiber);
            transaction.commit();
            session.close();
            return "student data updated successfully...";
        }

        return "student data not updated...";
    }

    public String deleteStudent(int id) {

        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        Student_hiber student_hiber = session.get(Student_hiber.class, id);

        if (student_hiber != null) {
            session.delete(student_hiber);
            transaction.commit();
            session.close();
            return "student deleted successfully...";
        }

        session.close();
        return "student not found...";
    }

}
