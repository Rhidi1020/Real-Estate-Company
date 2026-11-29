package com.example.realestatecompany.legalOfficer;

import java.io.Serializable;
import java.util.StringJoiner;

public class LegalOfficer implements Serializable {
    private String officerId;
    private String name;
    private String email;
    private String phone;
    private String address;
    private String barLicenseNo;
    private String department;
    private String status;

    public LegalOfficer(String officerId, String name, String email, String phone, String address, String barLicenseNo, String department, String status) {
        this.officerId = officerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.barLicenseNo = barLicenseNo;
        this.department = department;
        this.status = status;
    }

    public String getOfficerId() {
        return officerId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public String getBarLicenseNo() {
        return barLicenseNo;
    }

    public String getDepartment() {
        return department;
    }

    public String getStatus() {
        return status;
    }

    public void setOfficerId(String officerId) {
        this.officerId = officerId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setBarLicenseNo(String barLicenseNo) {
        this.barLicenseNo = barLicenseNo;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void verifyTitleOwnership() {
        System.out.println("Verifying property ownership records and generating title clearance status.");
    }

    public void draftAgreements() {
        System.out.println("Drafting and generating purchase and lease agreements.");
    }

    public void verifyRegulatoryCompliance() {
        System.out.println("Verifying regulatory compliance checklist and issuing legal clearance certificates.");
    }

    public void manageRegistrationDocuments() {
        System.out.println("Preparing and managing property registration documentation.");
    }

    public void reviewKycDocuments() {
        System.out.println("Reviewing and approving customer legal and KYC documents.");
    }

    public void resolveLegalCases() {
        System.out.println("Tracking and resolving legal disputes, encumbrances and NOC requests.");
    }

    public void maintainAuditLogs() {
        System.out.println("Maintaining legal audit logs and compliance reports.");
    }

    public void issueHandoverClearance() {
        System.out.println("Coordinating handover sign-off and issuing final legal clearance.");
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", LegalOfficer.class.getSimpleName() + "[", "]")
                .add("officerId='" + getOfficerId() + "'")
                .add("name='" + getName() + "'")
                .add("email='" + getEmail() + "'")
                .add("phone='" + getPhone() + "'")
                .add("address='" + getAddress() + "'")
                .add("barLicenseNo='" + getBarLicenseNo() + "'")
                .add("department='" + getDepartment() + "'")
                .add("status='" + getStatus() + "'")
                .toString();
    }
}
