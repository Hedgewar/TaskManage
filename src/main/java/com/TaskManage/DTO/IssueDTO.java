package com.TaskManage.DTO;

import lombok.Builder;

import java.time.LocalDateTime;

import com.TaskManage.Enum.IssuePriority;
import com.TaskManage.Enum.IssueStatus;
import com.TaskManage.Enum.IssueType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class IssueDTO {
    public Long id;
    public String issuekey;
    public String issueDescription;
    public IssueType issueType;
    public IssueStatus issueStatus;
    public IssuePriority issuePriority;
    public LocalDateTime createdAt;
    public LocalDateTime updatedAt;
    public LocalDateTime dueDate;
    public String assignedEmail;
    public String reportedEmail;
    public Long sprintId;
    public Long epicId;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getIssueKey() {
        return issuekey;
    }
    public void setIssueKey(String issuekey) {
        this.issuekey = issuekey;
    }
    public String getIssueTitle() {
        return issueDescription;
    }
    public void setIssueTitle(String issueDescription) {
        this.issueDescription = issueDescription;
    }
    public String getIssueDescription() {
        return issueDescription;
    }
    public void setIssueDescription(String issueDescription) {
        this.issueDescription = issueDescription;
    }
    public IssueType getIssueType() {
        return issueType;
    }
    public void setIssueType(IssueType issueType) {
        this.issueType = issueType;
    }
    public IssueStatus getIssueStatus() {
        return issueStatus;
    }
    public void setIssueStatus(IssueStatus issueStatus) {
        this.issueStatus = issueStatus;
    }
    public IssuePriority getPriority() {
        return issuePriority;
    }
    public void setPriority(IssuePriority issuePriority) {
        this.issuePriority = issuePriority;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    public LocalDateTime getDueDate() {
        return dueDate;
    }
    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }
    public String getAssignedEmail() {
        return assignedEmail;
    }
    public void setAssignedEmail(String assignedEmail) {
        this.assignedEmail = assignedEmail;
    }
    public String getReportedEmail() {
        return reportedEmail;
    }
    public void setReportedEmail(String reportedEmail) {
        this.reportedEmail = reportedEmail;
    }
    public Long getSprintId() {
        return sprintId;
    }
    public void setSprintId(Long sprintId) {
        this.sprintId = sprintId;
    }
    public Long getEpicId() {
        return epicId;
    }
    public void setEpicId(Long epicId) {
        this.epicId = epicId;
    }
}