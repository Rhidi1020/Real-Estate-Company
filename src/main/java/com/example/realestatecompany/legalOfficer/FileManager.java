package com.example.realestatecompany.legalOfficer;

import java.io.*;
import java.util.ArrayList;

public class FileManager {
    // Binary object files used by the Legal Officer (User-10) views
    public static final String OWNERSHIP_RECORDS_FILE = "ownershipRecords.bin";
    public static final String LEGAL_AGREEMENTS_FILE = "legalAgreements.bin";
    public static final String COMPLIANCE_CHECKLISTS_FILE = "complianceChecklists.bin";
    public static final String REGISTRATION_DOCUMENTS_FILE = "registrationDocuments.bin";
    public static final String KYC_DOCUMENTS_FILE = "kycDocuments.bin";
    public static final String LEGAL_CASES_FILE = "legalCases.bin";
    public static final String AUDIT_LOGS_FILE = "auditLogs.bin";
    public static final String HANDOVER_CLEARANCES_FILE = "handoverClearances.bin";

    // Shared with the Sales Executive (properties come from listings, handovers come from confirmed sales)
    public static final String PROPERTY_LISTINGS_FILE = com.example.realestatecompany.salesExecutive.FileManager.PROPERTY_LISTINGS_FILE;
    public static final String SALE_RECORDS_FILE = com.example.realestatecompany.salesExecutive.FileManager.SALE_RECORDS_FILE;

    public static <T> void saveList(String fileName, ArrayList<T> list) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(list);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static <T> ArrayList<T> loadList(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (ArrayList<T>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();
        }
    }

    /** IDs of every property listed by the Sales Executive, used by the Legal Officer's property drop-downs. */
    public static ArrayList<String> loadPropertyIds() {
        ArrayList<String> ids = new ArrayList<>();
        ArrayList<com.example.realestatecompany.salesExecutive.PropertyListing> listings = loadList(PROPERTY_LISTINGS_FILE);
        for (com.example.realestatecompany.salesExecutive.PropertyListing p : listings) ids.add(p.getPropertyId());
        return ids;
    }
}
