package com.TaskManage.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.TaskManage.DTO.IssueDTO;
import com.TaskManage.Entity.IssueComment;
import com.TaskManage.Enum.IssueStatus;
import com.TaskManage.Service.IssueService;

import lombok.AllArgsConstructor;



@RestController
@RequestMapping("/api/issues")
@AllArgsConstructor

public class IssueController {
    @Autowired
    @SuppressWarnings("FieldMayBeFinal")
    private IssueService issueservice;

    @PostMapping("/create")
    public ResponseEntity<IssueDTO> createIssue(@RequestBody IssueDTO issue) {
        IssueDTO createdIssue = issueservice.createIssue(issue);
        return ResponseEntity.ok(createdIssue);
    }
    @GetMapping("/{id}")
    public ResponseEntity<IssueDTO>getById(@PathVariable Long id){
        IssueDTO issueDTO=issueservice.getIssueById(id);
        return ResponseEntity.ok(issueDTO);
    }
    @GetMapping("/{email}")
    public ResponseEntity<List<IssueDTO>>getByEmail(@PathVariable String email){
        List<IssueDTO> issueDTOs=issueservice.getByAssignedEmail(email);
        return ResponseEntity.ok(issueDTOs);
    }
    @PostMapping("/{id}/comment")
    public ResponseEntity<IssueComment>addComment(@PathVariable Long id,@PathVariable String author,@PathVariable String body){
        return ResponseEntity.ok(issueservice.addComment(id,author,body));
    }
    @GetMapping("/{sprintId}")
    public ResponseEntity<List<IssueDTO>>getBySprintId(@PathVariable Long sprintId){
        List<IssueDTO> issueDTOs=issueservice.getBySprint(sprintId);
        return ResponseEntity.ok(issueDTOs);
    }
    @PutMapping("/{id}/updateStatus")
    public  ResponseEntity<IssueDTO>updateStatus(@PathVariable Long id,@RequestParam IssueStatus status,@RequestParam String performBy){
        return ResponseEntity.ok(issueservice.updateIssueStatus(id,status,performBy));

    }
    @GetMapping("/search")
    public ResponseEntity<List<IssueDTO>>searchIssues(@RequestParam Map<String, String> filter){
        List<IssueDTO> issueDTOs=issueservice.search(filter);
        return ResponseEntity.ok(issueDTOs);
    }
}
