package com.capgemini.hibernate_app.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.capgemini.hibernate_app.entity.Employee;

public class EmployeeDao {

    EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("PU01");

    public String saveEmployee(Employee employee) {

        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction entityTransaction = entityManager.getTransaction();

        entityTransaction.begin();
        entityManager.persist(employee);
        entityTransaction.commit();

        entityManager.close();

        return "employee saved successfully...";
    }

    public String saveAllEmployees(List<Employee> employee) {

        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction entityTransaction = entityManager.getTransaction();

        entityTransaction.begin();

        for (Employee e : employee) {
            entityManager.persist(e);
        }

        entityTransaction.commit();
        entityManager.close();

        return "employee list is successfully saved...";
    }

}
