package com.TaskManage.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import com.TaskManage.Enum.Role;

import lombok.*;
@Entity
@Table(name = "user_profiles")

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class UserProfileUpdate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String userName;
    @Column(unique = true)

    private String email;
    private Role role;            
    private String department;

    private String designation;

    private String organizationName;

    @Builder.Default
    private boolean active=true;
    @Builder.Default
    private LocalDateTime createdAt=LocalDateTime.now();

    public Long getUserId() {
        return userId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public String getUserName() {
        return userName;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public String getDesignation() {
        return designation;
    }
    public void setDesignation(String designation) {
        this.designation = designation;
    }
    public String getOrganizationName() {
        return organizationName;
    }
    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
    }
    public boolean isActive() {
        return active;
    }
    public void setActive(boolean active) {
        this.active = active;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    public Role getRole(){
        return role;
    }
    public void setRole(Role role){
        this.role=role;
    }

}
