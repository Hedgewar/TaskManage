package com.TaskManage.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="issue_comments",indexes = {
        @Index(name = "idx_issue_id", columnList = "issueId")
})
public class IssueComment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="issueId", nullable = false)
    private Long issueId;
   
    @Column(unique = true, nullable = false)
    private String authorEmail;

    @Column(length = 5000)
    private String body;

    private LocalDateTime createdAt=LocalDateTime.now();
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Long getIssueId() {
        return issueId;
    }
    public void setIssueId(Long issueId) {
        this.issueId = issueId;
    }
    public String getAuthorEmail() {
        return authorEmail;
    }
    public void setAuthorEmail(String authorEmail) {
        this.authorEmail = authorEmail;
    }
    public String getBody() {
        return body;
    }
    public void setBody(String body) {
        this.body = body;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
