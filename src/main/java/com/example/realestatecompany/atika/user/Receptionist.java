package com.example.realestatecompany.atika.user;

public class Receptionist extends User {

    private String receptionistId;

    public Receptionist(String userId, String name, String password,
                        String email, String phoneNo,
                        String receptionistId) {

        this.userId = userId;
        this.name = name;
        this.password = password;
        this.email = email;
        this.phoneNo = phoneNo;

        this.receptionistId = receptionistId;
    }

    public String getReceptionistId() {
        return receptionistId;
    }

    public void setReceptionistId(String receptionistId) {
        this.receptionistId = receptionistId;
    }

    @Override
    public String toString() {
        return "Receptionist{" +
                "receptionistId='" + receptionistId + '\'' +
                ", userId='" + userId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNo='" + phoneNo + '\'' +
                '}';
    }
}