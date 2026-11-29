package com.example.realestatecompany.salesExecutive;

import java.io.Serializable;
import java.util.StringJoiner;

public class Advertisement implements Serializable {
    private String adId;
    private String propertyId;
    private String adTitle;
    private String platform;
    private double adBudget;
    private int viewsCount;
    private int clicksCount;
    private String adStatus;

    public Advertisement(double adBudget, String adId, String adStatus, String adTitle, int clicksCount, String platform, String propertyId, int viewsCount) {
        this.adBudget = adBudget;
        this.adId = adId;
        this.adStatus = adStatus;
        this.adTitle = adTitle;
        this.clicksCount = clicksCount;
        this.platform = platform;
        this.propertyId = propertyId;
        this.viewsCount = viewsCount;
    }

    public double getAdBudget() {
        return adBudget;
    }

    public String getAdId() {
        return adId;
    }

    public String getAdStatus() {
        return adStatus;
    }

    public String getAdTitle() {
        return adTitle;
    }

    public int getClicksCount() {
        return clicksCount;
    }

    public String getPlatform() {
        return platform;
    }

    public String getPropertyId() {
        return propertyId;
    }

    public int getViewsCount() {
        return viewsCount;
    }


    public void setAdBudget(double adBudget) {
        this.adBudget = adBudget;
    }

    public void setAdId(String adId) {
        this.adId = adId;
    }

    public void setAdStatus(String adStatus) {
        this.adStatus = adStatus;
    }

    public void setAdTitle(String adTitle) {
        this.adTitle = adTitle;
    }

    public void setClicksCount(int clicksCount) {
        this.clicksCount = clicksCount;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public void setPropertyId(String propertyId) {
        this.propertyId = propertyId;
    }

    public void setViewsCount(int viewsCount) {
        this.viewsCount = viewsCount;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", Advertisement.class.getSimpleName() + "[", "]")
                .add("adBudget=" + getAdBudget())
                .add("adId='" + getAdId() + "'")
                .add("adStatus='" + getAdStatus() + "'")
                .add("adTitle='" + getAdTitle() + "'")
                .add("clicksCount=" + getClicksCount())
                .add("platform='" + getPlatform() + "'")
                .add("propertyId='" + getPropertyId() + "'")
                .add("viewsCount=" + getViewsCount())
                .toString();
    }
}

