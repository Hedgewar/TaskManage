package com.TaskManage.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import com.TaskManage.Entity.WorkFlowTransaction;

@Repository
public interface WorkFlowTransactionRepository extends JpaRepository<WorkFlowTransaction,Long> {
    List<WorkFlowTransaction> findByWorkFlowId(Long workFlowId);
    List<WorkFlowTransaction>findByWorkFlowIdAndFromStatus(Long workFlowId,com.TaskManage.Enum.IssueStatus fromStatus);
}
