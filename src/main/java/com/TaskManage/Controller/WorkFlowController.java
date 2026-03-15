package com.TaskManage.Controller;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import java.util.List;
import com.TaskManage.Service.WorkFlowService;
import com.TaskManage.Entity.WorkFlow;
import com.TaskManage.Repository.WorkFlowRepository;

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
    @DeleteMapping("/delete/{id}")
     public ResponseEntity<String>delete(@PathVariable Long id){
        workFlowRepo.deleteById(id);
        return ResponseEntity.ok("WorkFlow deleted successfully");
     }
}
