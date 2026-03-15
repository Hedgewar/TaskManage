package com.TaskManage.Entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import com.TaskManage.Enum.IssueType;
import com.TaskManage.Enum.IssueStatus;
import com.TaskManage.Enum.IssuePriority;
@Entity
@Table(name = "issues")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Issue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(nullable = false)
    private String issueTitle;
    @Column(unique = true, nullable = false)
    private String issueKey;
    @Column(length = 2000)
    private String issueDescription;
    @Enumerated(EnumType.STRING)
    private IssueType issueType;
    @Enumerated(EnumType.STRING)
    private IssueStatus issueStatus;
    @Enumerated(EnumType.STRING)
    private IssuePriority priority;

    private String assignedEmail;
    private String reportedEmail;

    @Builder.Default
    private LocalDateTime createdAt=LocalDateTime.now();

    @Builder.Default
    private LocalDateTime updatedAt=LocalDateTime.now();
    private LocalDateTime dueDate;

    private Long sprintId;
    private Long epicId;

    private Long parentIssueId;
    private Long projectId;
    private Integer backLogPosition;

    public Long getId() {
        return Id;
    }
    public void setId(Long id) {
        Id = id;
    }
    public String getIssueTitle() {
        return issueTitle;
    }
    public void setIssueTitle(String issueTitle) {
        this.issueTitle = issueTitle;
    }
    public String getIssueKey() {
        return issueKey;
    }
    public void setIssueKey(String issueKey) {
        this.issueKey = issueKey;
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
        return priority;
    }
    public void setPriority(IssuePriority priority) {
        this.priority = priority;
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
    public Long getParentIssueId() {
        return parentIssueId;
    }
    public void setParentIssueId(Long parentIssueId) {
        this.parentIssueId = parentIssueId;
    }
    public Integer getBackLogPosition() {
        return backLogPosition;
    }
    public void setBackLogPosition(Integer backLogPosition) {
        this.backLogPosition = backLogPosition;
    }
    public Long getProjectId() {
        return projectId;
    }
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }
}
