package com.java.hibernate_app.prac.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.java.hibernate_app.prac.entity.Emp;

public class EmployeeDao {

    EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("PU01");

    EntityManager entityManager = entityManagerFactory.createEntityManager();

    public String saveEmployee(Emp employee) {

        EntityTransaction entityTransaction = entityManager.getTransaction();

        entityTransaction.begin();
        entityManager.persist(employee);
        entityTransaction.commit();

        return "employee data saved successfully again...";
    }

    public void showallEmp() {

    }

}
