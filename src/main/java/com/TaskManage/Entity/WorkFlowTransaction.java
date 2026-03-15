package com.TaskManage.Entity;

import jakarta.persistence.*;
import lombok.*;
import com.TaskManage.Enum.IssueStatus;
import com.TaskManage.Enum.Role;

@Entity
@Table(name="workFlow_Transactions",indexes={@Index(name="id_wf_from_to",columnList="workFlow_id,from_status,to_status")})
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WorkFlowTransaction {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="workFlow_id",nullable=false)
    private WorkFlow workFlow;

    @Enumerated(EnumType.STRING)
    @Column(name = "from_status")
    private IssueStatus fromStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "to_status")
    private IssueStatus toStatus;

    private String name;

    @Enumerated(EnumType.STRING)
    private Role allowedRole;

    




}
