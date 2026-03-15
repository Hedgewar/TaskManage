package com.TaskManage.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import com.TaskManage.Entity.WorkFlow;


public interface WorkFlowRepository extends JpaRepository<WorkFlow,Long> {
    Optional<WorkFlow> findByName(String name);

}
