package com.example.realestatecompany.Rhidi;

import com.example.realestatecompany.Employee;

public class Accountant extends Employee {
    protected String name;
    protected int age;
    protected int nidNUmber;
    protected String address;
    protected String phoneNumber;

    public Accountant(String name, String email, String phoneNumber, int age, int nidNumber, String name1, int age1, int nidNUmber, String address, String phoneNumber1) {
        super(name, email, phoneNumber, age, nidNumber);
        this.name = name1;
        this.age = age1;
        this.nidNUmber = nidNUmber;
        this.address = address;
        this.phoneNumber = phoneNumber1;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public int getAge() {
        return age;
    }

    @Override
    public void setAge(int age) {
        this.age = age;
    }

    public int getNidNUmber() {
        return nidNUmber;
    }

    public void setNidNUmber(int nidNUmber) {
        this.nidNUmber = nidNUmber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return "Accountant{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", nidNUmber=" + nidNUmber +
                ", address='" + address + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", age=" + age +
                ", nidNumber=" + nidNumber +
                '}';
    }
}
