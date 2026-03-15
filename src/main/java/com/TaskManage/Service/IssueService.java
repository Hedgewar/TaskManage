package com.TaskManage.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.TaskManage.DTO.IssueDTO;
import com.TaskManage.Entity.Issue;
import com.TaskManage.Entity.IssueComment;
import com.TaskManage.Entity.Sprint;
import com.TaskManage.Enum.IssueStatus;
import com.TaskManage.Repository.IssueCommentRepository;
import com.TaskManage.Repository.IssueRepository;
import com.TaskManage.Repository.SprintRepository;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class IssueService {
    @Autowired
    private IssueRepository issueRepo;

    @Autowired
    private IssueCommentRepository issueCommentRepo;

    @Autowired
    private SprintRepository sprintRepo;

    
    @SuppressWarnings("unused")
    private String generateIssueKey(Long id) {
        return "PROJECT_" + id;
    }

    @Transactional
    public IssueDTO createIssue(IssueDTO dto){

        Issue issue = new Issue();
        issue.setIssueKey(dto.getIssueKey());
        issue.setIssueTitle(dto.getIssueTitle());
        issue.setIssueDescription(dto.issueDescription);
        issue.setIssueType(dto.issueType);
        issue.setPriority(dto.issuePriority);
        issue.setIssueStatus(dto.issueStatus);
        issue.setAssignedEmail(dto.assignedEmail);
        issue.setReportedEmail(dto.reportedEmail);
        issue.setDueDate(dto.dueDate);
        issue = issueRepo.save(issue);

        return toDTO(issue);


    }
    @Transactional
    public IssueComment addComment(Long issueId,String authorEmail,String body){
        IssueComment comment = new IssueComment();
        comment.setIssueId(issueId);
        comment.setAuthorEmail(authorEmail);
        comment.setBody(body);
        return issueCommentRepo.save(comment);
    }
    public IssueDTO getIssueById(Long id){
        @SuppressWarnings("null")
        Issue issue=issueRepo.findById(id).orElseThrow(()->new RuntimeException("Issue not found"));
        return toDTO(issue);
    }
    public List<IssueDTO>getByAssignedEmail(String email){
       return issueRepo.findByAssignedEmail(email).stream().map(this::toDTO).collect(Collectors.toList());
    }
    public List<IssueDTO>getBySprint(Long sprintId){
        return issueRepo.findBySprintId(sprintId).stream().map(this::toDTO).collect(Collectors.toList());
    }
    @Transactional
    public IssueDTO updateIssueStatus(Long id,IssueStatus status,String performBy){
        @SuppressWarnings("null")
        Issue issue=issueRepo.findById(id).orElseThrow(()->new RuntimeException("Issue not found"));
        IssueStatus newStatus = issue.getIssueStatus();
        issue.setIssueStatus(newStatus);
        issue.getUpdatedAt();
        return toDTO(issue);
    }
    @SuppressWarnings("null")
    @Transactional
    public Sprint createSprint(Sprint sprint){
        return sprintRepo.save(sprint);
    }
    public List<IssueDTO> search(Map<String,String>filter){
        if(filter.containsKey("assignee")){
            return getByAssignedEmail(filter.get("assignee"));
        }
        if(filter.containsKey("sprintId")){
            Long sprintId=Long.valueOf(filter.get("sprintId"));
            return issueRepo.findBySprintId(sprintId).stream().map(this::toDTO).collect(Collectors.toList());
        }
        if(filter.containsKey("status")){
            IssueStatus status=IssueStatus.valueOf(filter.get("status"));
            return issueRepo.findByIssueStatus(status).stream().map(this::toDTO).collect(Collectors.toList());
        }
        return issueRepo.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }
     

     private IssueDTO toDTO(Issue issue){
        IssueDTO dto =new IssueDTO();
        dto.setId(issue.getId());
        dto.setIssueKey(issue.getIssueKey());
        dto.setIssueTitle(issue.getIssueTitle());
        dto.setIssueDescription(issue.getIssueDescription());
        dto.setIssueType(issue.getIssueType());
        dto.setPriority(issue.getPriority());
        dto.setIssueStatus(issue.getIssueStatus());
        dto.setAssignedEmail(issue.getAssignedEmail());
        dto.setReportedEmail(issue.getReportedEmail());
        dto.setSprintId(issue.getSprintId());
        dto.setEpicId(issue.getEpicId());
        dto.setCreatedAt(issue.getCreatedAt());
        dto.setUpdatedAt(issue.getUpdatedAt());
        dto.setDueDate(issue.getDueDate());
        return dto;
    }
}
