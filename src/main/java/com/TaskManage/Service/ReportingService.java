package com.TaskManage.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.TaskManage.Entity.Issue;
import com.TaskManage.Entity.Sprint;
import com.TaskManage.Enum.IssueStatus;
import com.TaskManage.Enum.SprintState;
import com.TaskManage.Repository.IssueRepository;
import com.TaskManage.Repository.SprintRepository;

@Service
public class ReportingService {
	
	@Autowired
	private IssueRepository issueRepo;
	@Autowired
	private SprintRepository sprintRepo;
	
	
	public Map<String,Object>burndown(Long sprintId){
		
		@SuppressWarnings("null")
		Sprint sprint = sprintRepo.findById(sprintId).orElseThrow(()-> new RuntimeException("sprint not found"));
		List<Issue>issues=issueRepo.findBySprintId(sprintId);
		
		int totalTask=issues.size();
		Map<String,Object> chart=new LinkedHashMap<>();
		
		LocalDateTime start = sprint.getStartDate();
		LocalDateTime end=sprint.getEndDate()!=null? sprint.getEndDate():LocalDateTime.now();
		
		for(LocalDateTime date=start;!date.isAfter(end);date=date.plusDays(1) ) {
			int done = (int)issues.stream().filter(i->"DONE".equals(i.getIssueStatus().name())).count();
			chart.put(date.toString(), totalTask-done);
		}
		
		Map<String,Object>response= new HashMap<>();
		response.put("sprintId", sprintId);
		response.put("burnDown", chart);
		
		return response;
	}
	
	
	public Map<String,Object>velocity(Long projectId){
		
		List<Sprint>completedSprints=sprintRepo.findByProjectId(projectId) 
											   .stream()
											   .filter(s-> s.getState()==SprintState.COMPLETED).collect(Collectors.toList());
		
		Map<String,Integer>velocity= new LinkedHashMap<>();
		for(Sprint sprint:completedSprints) {
			int doneIssues=(int)issueRepo.findBySprintId(sprint.getId()).stream().filter(i-> i.getIssueStatus()==IssueStatus.DONE).count();
			
			velocity.put(sprint.getSprintname(),doneIssues);
		}
		
		Map<String,Object>response=new HashMap<>();
		response.put("projectId", projectId);
		response.put("velocity", velocity);
		
		return response;
		
		
	}

	
	public Map<String,Object>sprintRepot(Long sprintId){
		
		List<Issue>issues= issueRepo.findBySprintId(sprintId);
		
		long completed= issues.stream().filter(i->i.getIssueStatus()==IssueStatus.DONE).count();
		
		Map<String,Object> response= new HashMap<>();
		response.put("totalIssues", issues.size());
		response.put("completed", completed);
		response.put("incomplete", issues.size()-completed);
		return response;
		
	}
	
	
	
	public Map<String,Object>epicReport(Long epicId){
		@SuppressWarnings("null")
		List<Issue> stories = issueRepo.findById(epicId)
			.map(List::of)
			.orElseGet(List::of);
		
		long completed= stories.stream().filter(i-> i.getIssueStatus()==IssueStatus.DONE).count();
		
		int progress=stories.isEmpty() ?0 :(int)(completed*100/stories.size());
		
		Map<String,Object>response= new HashMap<>();
		
		response.put("epicId", epicId);
		response.put("totalStories", stories.size());
		response.put("completedStories", completed);
		response.put("progressPercentage",progress );
		
		return response;
	}
	
	
	public Map<String,Object>workLoad(Long sprintId){
		
		List<Issue>issues=issueRepo.findBySprintId(sprintId) ;
		
		Map<Object,Long>workload = issues.stream()
			.collect(Collectors.groupingBy(
				i -> i.getAssignedEmail() != null ? i.getAssignedEmail() : "Unassigned",
				Collectors.counting()
			));
		
		Map<String,Object>response= new HashMap<>();
		response.put("workload", workload);
		
		return response;
		
		
	}
	
	
	public Map<String,Object>cumulativeFlow(Long sprintId){
		
		List<Issue>issues= issueRepo.findBySprintId(sprintId);
		
		Map<IssueStatus,Long>cfd= issues.stream().collect(Collectors.groupingBy(Issue::getIssueStatus, Collectors.counting()));
		
		
		Map<String,Object>response= new HashMap<>();
		
		response.put("cumulativeFlow", cfd);
		
		return response;
		
	}
}



