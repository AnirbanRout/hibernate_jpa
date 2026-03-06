package com.capgemini.hibernate_app.entity;

import java.time.LocalDate;
import java.util.Objects;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "emp_id", nullable = false, unique = true)
    private int empid;

    @Column(name = "emp_name")
    private String empname;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password;

    @Column(name = "date_of_birth")
    private LocalDate dateofbirth;

    @Column(name = "gender")
    private String gender;

    @Column(name = "salary")
    private double salary;

    @Column(name = "phone")
    private long phone;

    @OneToOne(mappedBy = "employee", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    private Address address;

    // No Argument Constructor
    public Employee() {
    }

    // All Argument Constructor
    public Employee(int empid, String empname, String email, String password,
            LocalDate dateofbirth, String gender, double salary,
            long phone, Address address) {
        this.empid = empid;
        this.empname = empname;
        this.email = email;
        this.password = password;
        this.dateofbirth = dateofbirth;
        this.gender = gender;
        this.salary = salary;
        this.phone = phone;
        this.address = address;
    }

    // Getters and Setters
    public int getEmpid() {
        return empid;
    }

    public void setEmpid(int empid) {
        this.empid = empid;
    }

    public String getEmpname() {
        return empname;
    }

    public void setEmpname(String empname) {
        this.empname = empname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDate getDateofbirth() {
        return dateofbirth;
    }

    public void setDateofbirth(LocalDate dateofbirth) {
        this.dateofbirth = dateofbirth;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public long getPhone() {
        return phone;
    }

    public void setPhone(long phone) {
        this.phone = phone;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    // toString()
    @Override
    public String toString() {
        return "Employee{" +
                "empid=" + empid +
                ", empname='" + empname + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", dateofbirth=" + dateofbirth +
                ", gender='" + gender + '\'' +
                ", salary=" + salary +
                ", phone=" + phone +
                ", address=" + address +
                '}';

    }

    @Override
    public int hashCode() {
        return Objects.hash(empid, empname, email, password, dateofbirth, gender, salary, phone, address);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Employee other = (Employee) obj;

        return empid == other.empid &&
                Double.compare(other.salary, salary) == 0 &&
                phone == other.phone &&
                Objects.equals(empname, other.empname) &&
                Objects.equals(email, other.email) &&
                Objects.equals(password, other.password) &&
                Objects.equals(dateofbirth, other.dateofbirth) &&
                Objects.equals(gender, other.gender) &&
                Objects.equals(address, other.address);
    }

}
