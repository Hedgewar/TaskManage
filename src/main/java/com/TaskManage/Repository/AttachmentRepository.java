package com.TaskManage.Repository;

import com.TaskManage.Entity.Attachment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AttachmentRepository extends JpaRepository<Attachment, Long> {
    List<Attachment> findByIssue_Id(Long issueId);

}
