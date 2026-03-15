package com.TaskManage.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.TaskManage.Entity.Issue;
import com.TaskManage.Entity.Sprint;
import com.TaskManage.Enum.IssueStatus;
import com.TaskManage.Enum.SprintState;
import com.TaskManage.Repository.IssueRepository;
import com.TaskManage.Repository.SprintRepository;

import jakarta.transaction.Transactional;


@Service
public class SprintService {
    @Autowired
    private SprintRepository sprintRepo;

    @Autowired
    private IssueRepository issueRepo;

    public Sprint create(Sprint sprint){
        sprint.setState(SprintState.PLANNED);

        return sprintRepo.save(sprint);
    }
    @Transactional
    public Issue assignIssueToSprint(Long sprintId,Long issueId){
        @SuppressWarnings("null")
        Sprint sprint =sprintRepo.findById(sprintId).orElseThrow(()->new RuntimeException("Sprint is not found"));
        @SuppressWarnings("null")
        Issue issue = issueRepo.findById(issueId).orElseThrow(()-> new RuntimeException("Issue not found"));
        if(sprint.getState()==SprintState.COMPLETED){
            throw new RuntimeException("can not add task to completed sprint");
        }
        issue.setSprintId(sprintId);
        return issueRepo.save(issue);
    }
    @Transactional
    public Sprint startSprint(Long sprintId){
        @SuppressWarnings("null")
        Sprint sprint =sprintRepo.findById(sprintId).orElseThrow(()->new RuntimeException("Sprint is not found"));
        if(sprint.getState()!=SprintState.PLANNED){
            throw new RuntimeException("can not start sprint that is not in planned state");
        }
        sprint.setState(SprintState.ACTIVE);
        if(sprint.getStartDate()==null){
            sprint.setStartDate(LocalDateTime.now());
        }
        return sprintRepo.save(sprint);
    }
    @Transactional
    public Sprint completeSprint(Long sprintId){
        @SuppressWarnings("null")
        Sprint sprint =sprintRepo.findById(sprintId).orElseThrow(()->new RuntimeException("Sprint is not found"));
        if(sprint.getState()!=SprintState.ACTIVE){
            throw new RuntimeException("can not complete sprint that is not in active state");
        }
        sprint.setState(SprintState.COMPLETED);
        if(sprint.getEndDate()==null){
            sprint.setEndDate(LocalDateTime.now());
        }
        List<Issue> issues=issueRepo.findBySprintId(sprintId);
        for(Issue i:issues){
            if(i.getIssueStatus()!=IssueStatus.DONE){
                i.setIssueStatus(IssueStatus.TODO);
                i.setSprintId(null);
                issueRepo.save(i);
            }
        }
        return sprintRepo.save(sprint);
    }
    public Map<String,Object>getBurnDownData(Long sprintId){
        @SuppressWarnings("null")
        Sprint sprint =sprintRepo.findById(sprintId).orElseThrow(()->new RuntimeException("Sprint is not found"));
        LocalDateTime startDate=sprint.getStartDate();
        LocalDateTime endDate=sprint.getEndDate() !=null ? sprint.getEndDate() : LocalDateTime.now();
        List<Issue> issues=issueRepo.findBySprintId(sprintId);
        int totalTasks=issues.size();
        Map<String,Object> chart =new LinkedHashMap<>();
        LocalDateTime curser=startDate;
        while(!curser.isAfter(endDate)){
            int complete=(int)issues.stream().filter(i->i.getIssueStatus()==IssueStatus.DONE).count();
            chart.put(curser.toString(),totalTasks -complete);
            curser=curser.plusDays(1);
        }
        Map<String,Object> response =new HashMap<>();
        response.put("sprintId",sprintId);
        response.put("StartDate",startDate);
        response.put("endDate",endDate);
        response.put("BurnDown",chart);

        return response;
    }
}


