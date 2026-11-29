package com.example.realestatecompany.salesExecutive;

import java.io.*;
import java.util.ArrayList;

public class FileManager {
    // Binary object files used by the Sales Executive (User-9) views
    public static final String CUSTOMER_LEADS_FILE = "customerLeads.bin";
    public static final String PROPERTY_LISTINGS_FILE = "propertyListings.bin";
    public static final String CUSTOMER_INQUIRIES_FILE = "customerInquiries.bin";
    public static final String ADVERTISEMENTS_FILE = "advertisements.bin";
    public static final String SITE_VISITS_FILE = "siteVisits.bin";
    public static final String SALE_RECORDS_FILE = "saleRecords.bin";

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
}
