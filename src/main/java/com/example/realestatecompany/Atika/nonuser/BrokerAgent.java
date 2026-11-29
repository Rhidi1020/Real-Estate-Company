package com.example.realestatecompany.Atika.nonuser;

public class BrokerAgent {
    private final String agentId;

    private String name;
    private String agencyName;
    private String phone;
    private String email;
    private String nid;
    private String agentType;

    public BrokerAgent(String agentId, String name, String agencyName, String phone, String email, String nid, String agentType) {
        this.agentId = agentId;
        this.name = name;
        this.agencyName = agencyName;
        this.phone = phone;
        this.email = email;
        this.nid = nid;
        this.agentType = agentType;
    }

    public String getAgentId() {

        return agentId;
    }

    public String getName() {

        return name;
    }

    public void setName(String name) {

        this.name = name;
    }

    public String getAgencyName() {

        return agencyName;
    }

    public void setAgencyName(String agencyName) {

        this.agencyName = agencyName;
    }

    public String getPhone() {

        return phone;
    }

    public void setPhone(String phone) {

        this.phone = phone;
    }

    public String getEmail() {

        return email;
    }

    public void setEmail(String email) {

        this.email = email;
    }

    public String getNid() {

        return nid;
    }

    public void setNid(String nid) {

        this.nid = nid;
    }

    public String getAgentType() {

        return agentType;
    }

    public void setAgentType(String agentType) {

        this.agentType = agentType;
    }

    @Override
    public String toString() {
        return "BrokerAgent{" +
                "agentId='" + agentId + '\'' +
                ", name='" + name + '\'' +
                ", agencyName='" + agencyName + '\'' +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                ", nid='" + nid + '\'' +
                ", agentType='" + agentType + '\'' +
                '}';
    }
}
