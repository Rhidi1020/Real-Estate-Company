
package com.example.realestatecompany.afia.model;

import java.io.Serializable;
import java.time.LocalDate;

public class ProjectDelay implements Serializable {
    private String delayId;
    private String projectId;
    private String reason;
    private LocalDate revisedCompletionDate;
    private long delayDays;

    public ProjectDelay(String delayId, String projectId, String reason,
                        LocalDate revisedCompletionDate, long delayDays) {
        this.delayId = delayId;
        this.projectId = projectId;
        this.reason = reason;
        this.revisedCompletionDate = revisedCompletionDate;
        this.delayDays = delayDays;
    }

    public String getDelayId() {
        return delayId;
    }

    public String getProjectId() {
        return projectId;
    }

    public String getReason() {
        return reason;
    }

    public LocalDate getRevisedCompletionDate() {
        return revisedCompletionDate;
    }

    public long getDelayDays() {
        return delayDays;
    }
}
