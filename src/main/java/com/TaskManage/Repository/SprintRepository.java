package com.TaskManage.Repository;

import com.TaskManage.Entity.Sprint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.TaskManage.Enum.SprintState;
import java.util.List;


@Repository

public interface SprintRepository extends JpaRepository<Sprint,Long> {
    List<Sprint>findByProjectId(Long projectId);
    List<Sprint>findByState(SprintState state);
}
