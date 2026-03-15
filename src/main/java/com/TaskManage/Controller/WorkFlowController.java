package com.TaskManage.Controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.TaskManage.Entity.WorkFlow;
import com.TaskManage.Repository.WorkFlowRepository;
import com.TaskManage.Service.WorkFlowService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/workflows")
@RequiredArgsConstructor
public class WorkFlowController {
    @Autowired
    private WorkFlowService workFlowService;
    @Autowired
    private WorkFlowRepository workFlowRepo;
    @PostMapping("/create")
    public ResponseEntity<WorkFlow>createWorkFlow(@RequestBody WorkFlow workFlow){
         WorkFlow saved=workFlowService.createWorkFlow(workFlow);
        return ResponseEntity.ok(saved);
    }
    @PutMapping("/updateWorkflow/{id}")
    public ResponseEntity<WorkFlow>updateWorkFlow(@PathVariable Long id,@RequestBody WorkFlow updatedWorkFlow){
        WorkFlow updated=workFlowService.updateWorkFlow(id,updatedWorkFlow);
        return ResponseEntity.ok(updated);
    }
    @GetMapping("/{id}")
    public ResponseEntity<WorkFlow>getWorkFlowById(@PathVariable Long id){
        WorkFlow wf=workFlowService.getById(id);
        return ResponseEntity.ok(wf);
    }
    @GetMapping("/{name}")
    public ResponseEntity<WorkFlow>getWorkFlowByName(@PathVariable String name){
        WorkFlow wf=workFlowService.getWorkFlowByName(name);
        return ResponseEntity.ok(wf);
    }
    @GetMapping("/all")
    public ResponseEntity<List<WorkFlow>>getAllWorkFlows(){
        List<WorkFlow> wfs=workFlowService.getAllWorkFlows();
        return ResponseEntity.ok(wfs);
     }
    @SuppressWarnings("null")
    @DeleteMapping("/delete/{id}")
     public ResponseEntity<String>delete(@PathVariable Long id){
        workFlowRepo.deleteById(id);
        return ResponseEntity.ok("WorkFlow deleted successfully");
     }
}
