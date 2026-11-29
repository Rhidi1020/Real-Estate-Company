package com.example.realestatecompany.Rhidi;

import com.example.realestatecompany.User;

public class CEO extends User {
    protected String name;
    protected int age;
    protected int nidNumber;
    protected String email;
    protected String phoneNumber;

    public CEO(String name, String email, String phoneNumber, int age, int nidNumber, String name1, int age1, int nidNumber1, String email1, String phoneNumber1) {
        super(name, email, phoneNumber, age, nidNumber);
        this.name = name1;
        this.age = age1;
        this.nidNumber = nidNumber1;
        this.email = email1;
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

    @Override
    public int getNidNumber() {
        return nidNumber;
    }

    @Override
    public void setNidNumber(int nidNumber) {
        this.nidNumber = nidNumber;
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public void setEmail(String email) {
        this.email = email;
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
        return "CEO{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", nidNumber=" + nidNumber +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", age=" + age +
                ", nidNumber=" + nidNumber +
                '}';
    }
}
