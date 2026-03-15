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
import org.springframework.web.bind.annotation.RestController;

import com.TaskManage.Entity.Issue;
import com.TaskManage.Service.BackLogService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/back_log")
@RequiredArgsConstructor

public class BackLogController {
    @Autowired
	private BackLogService backLogService;
	
	
	@GetMapping("/{pojectId}")
	public ResponseEntity<List<Issue>> getBackLog(@PathVariable Long projectId){
		return ResponseEntity.ok(backLogService.getBackLog(projectId));
	}

	@PostMapping("/{projectId}/record")
	public ResponseEntity<String>record(@PathVariable(required=false)Long projectId, @RequestBody List<Long>orderedIssueIds){
		backLogService.recordBackLog(projectId, orderedIssueIds);
		return ResponseEntity.ok("BackLog recorded");
	}
	
	@PutMapping("/add-to-sprint/{issueId}/{sprintId}")
	public ResponseEntity<Issue>addIssueToSprint(@PathVariable Long issueId, @PathVariable Long sprintId){
		return ResponseEntity.ok(backLogService.addIssueToSprint(issueId, sprintId));
	}
	
	@GetMapping("/{projectId}/hierarchy")
	public ResponseEntity<Map<String,Object>>getHierarchy(@PathVariable(required=false) Long projectId){
		return ResponseEntity.ok(backLogService.getBackLogHierarchy(projectId));
	}

}
