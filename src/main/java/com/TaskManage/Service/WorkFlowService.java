package com.TaskManage.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.TaskManage.Entity.WorkFlow;
import com.TaskManage.Entity.WorkFlowTransaction;
import com.TaskManage.Repository.WorkFlowRepository;

import jakarta.transaction.Transactional;



@Service
public class WorkFlowService {
    
    @Autowired
    private WorkFlowRepository workFlowRepo;


    @Transactional
    public WorkFlow createWorkFlow(WorkFlow wf) {
        for(WorkFlowTransaction t:wf.getTransactions())t.getWorkFlow(); 
            return workFlowRepo.save(wf);
    }
    @Transactional
    public WorkFlow updateWorkFlow(Long id,WorkFlow updated) {
        WorkFlow wf=getById(id);
        wf.setName(updated.getName());
        wf.setDescription(updated.getDescription());
        wf.getTransactions().clear();

        if(updated.getTransactions()!=null){
            for(WorkFlowTransaction t:updated.getTransactions()){
                t.setWorkFlow(wf);
                wf.getTransactions().add(t);
            }
        }
        return workFlowRepo.save(wf);
    }
    @SuppressWarnings("null")
    public WorkFlow getById(Long id) {
        return workFlowRepo.findById(id).orElseThrow(()->new RuntimeException("WorkFlow not found"));
    }
    public WorkFlow getWorkFlowByName(String name) {
        return workFlowRepo.findByName(name).orElseThrow(()->new RuntimeException("WorkFlow not found"));
    }
    public List<WorkFlow> getAllWorkFlows() {
        return workFlowRepo.findAll();
    }


}
