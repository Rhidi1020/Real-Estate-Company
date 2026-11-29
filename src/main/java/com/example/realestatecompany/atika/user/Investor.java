package com.example.realestatecompany.atika.user;

public class Investor extends User {

    private String investorId;

    public Investor(
            String userId,
            String name,
            String password,
            String email,
            String phoneNo,
            String investorId) {

        this.userId = userId;
        this.name = name;
        this.password = password;
        this.email = email;
        this.phoneNo = phoneNo;
        this.investorId = investorId;
    }

    public String getInvestorId() {
        return investorId;
    }

    public void setInvestorId(String investorId) {
        this.investorId = investorId;
    }

    @Override
    public String toString() {
        return "Investor{" +
                "investorId='" + investorId + '\'' +
                ", userId='" + userId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNo='" + phoneNo + '\'' +
                '}';
    }
}
