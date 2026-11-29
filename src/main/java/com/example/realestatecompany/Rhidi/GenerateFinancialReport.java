package com.example.realestatecompany.Rhidi;

import java.time.LocalDate;

public class GenerateFinancialReport {
    private LocalDate startDate;
    private  LocalDate endDate;
    private String reportSummery;

    public GenerateFinancialReport(LocalDate startDate, LocalDate endDate, String reportSummery) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.reportSummery = reportSummery;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getReportSummery() {
        return reportSummery;
    }

    public void setReportSummery(String reportSummery) {
        this.reportSummery = reportSummery;
    }

    @Override
    public String toString() {
        return "GenerateFinancialReport{" +
                "startDate=" + startDate +
                ", endDate=" + endDate +
                ", reportSummery='" + reportSummery + '\'' +
                '}';
    }
}
