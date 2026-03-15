package com.TaskManage.Entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name="workFlows")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class WorkFlow {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true,nullable=false)
    private String name;

    @Column(length=3000)
    private String description;
    @Builder.Default
    private LocalDateTime createdAt=LocalDateTime.now();
    
    @Builder.Default
    @OneToMany(mappedBy="workFlow")
    private List<WorkFlowTransaction>transactions=new ArrayList<>();

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    public List<WorkFlowTransaction> getTransactions() {
        return transactions;
    }
    public void setTransactions(List<WorkFlowTransaction> transactions) {
        this.transactions = transactions;
    }



}
