package com.TaskManage.Controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.TaskManage.Entity.UserProfileUpdate;
import com.TaskManage.Enum.Role;
import com.TaskManage.Service.UserProfileUpdateService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/profile_update")
@RequiredArgsConstructor

public class UserProfileUpdateController {
    @Autowired
    private UserProfileUpdateService userProfileService;

    @PutMapping("updateProfile/{email}")
    public ResponseEntity<String>updateUserProfile(@RequestBody UserProfileUpdate profile){
        return ResponseEntity.ok(userProfileService.updateUserProfile(profile));
    }
    @GetMapping("/all")
    public ResponseEntity<List<UserProfileUpdate>>getAllUserProfile(){
        return ResponseEntity.ok(userProfileService.getAllProfile());
    }
    @GetMapping("/{email}")
    public ResponseEntity<UserProfileUpdate>getUserProfileByEmail(@PathVariable String email){
        return ResponseEntity.ok(userProfileService.getProfileByEmail(email));
    }
    @PutMapping("/updateNewRole")
    public ResponseEntity<UserProfileUpdate>updateNewRole(@RequestParam String userEmail, @RequestParam Role newRole){
        return ResponseEntity.ok(userProfileService.updateRole(userEmail, newRole));
    }
}
