package com.TaskManage.Entity;
import com.TaskManage.Enum.SprintState;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name="sprints")

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Sprint {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sprintname;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    @Enumerated(EnumType.STRING)
    private SprintState state;

    @Column(length = 2000)
    private String sprintdescription;

    @Builder.Default
    private LocalDateTime createdAt=LocalDateTime.now();

    private Long projectId;

    public void setState(SprintState state) {
        this.state = state;
    }
    public SprintState getState() {
        return state;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getSprintname() {
        return sprintname;
    }
    public void setSprintname(String sprintname) {
        this.sprintname = sprintname;
    }
    public LocalDateTime getStartDate() {
        return startDate;
    }
    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }
    public LocalDateTime getEndDate() {
        return endDate;
    }
    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }
    public String getSprintdescription() {
        return sprintdescription;
    }
    public void setSprintdescription(String sprintdescription) {
        this.sprintdescription = sprintdescription;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    public Long getProjectId(){
        return projectId;
    }
    public void setProjectId(Long projectId){
        this.projectId = projectId;
    }
    
}
