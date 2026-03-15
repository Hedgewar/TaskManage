package com.TaskManage.Controller;

import com.TaskManage.Entity.Issue;
import com.TaskManage.Entity.Sprint;
import com.TaskManage.Service.SprintService;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;



@RestController
@RequestMapping("/api/sprints")
@RequiredArgsConstructor

public class SprintController {
    @Autowired
    private SprintService sprintService;

    @PostMapping("/create")
    public ResponseEntity<Sprint> create(@RequestBody Sprint sprint) {
        return ResponseEntity.ok(sprintService.create(sprint));
    }
    @PutMapping("/assign/{sIssued}/issue/{issueId}")
    public ResponseEntity<Issue> assignIssue(@PathVariable Long sprintId,@PathVariable Long issueId){
        return ResponseEntity.ok(sprintService.assignIssueToSprint(sprintId,issueId));
    }
    @PutMapping("/{sprintId}/start")
    public ResponseEntity<Sprint> startSprint(@PathVariable Long sprintId) {
        return ResponseEntity.ok(sprintService.startSprint(sprintId));
    }
    @PutMapping("/{sprintId}/complete")
    public ResponseEntity<Sprint> completeSprint(@PathVariable Long sprintId) {
        return ResponseEntity.ok(sprintService.completeSprint(sprintId));
    }
    @GetMapping("/{sprintId}/burndown")
    public ResponseEntity<Map<String, Object>> getBurndown(@PathVariable Long sprintId) {
        return ResponseEntity.ok(sprintService.getBurnDownData(sprintId));
    }

}
