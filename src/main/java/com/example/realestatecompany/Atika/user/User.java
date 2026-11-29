package com.example.realestatecompany.Atika.user;

public class User {

    protected String userId;
    protected String name;
    protected String password;
    protected String email;
    protected String phoneNo;

    public static User verifyLogin(String givenUserId, String givenPassword) {

        User u = null;

        // later we will check login information

        return u;
    }

    public boolean changePassword(String oldPassword, String newPassword) {

        boolean hasPasswordChanged = false;

        // later we will change the password


        return hasPasswordChanged;
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }
}