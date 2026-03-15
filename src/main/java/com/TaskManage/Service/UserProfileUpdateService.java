package com.TaskManage.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.TaskManage.Entity.UserProfileUpdate;
import com.TaskManage.Enum.Role;
import com.TaskManage.Repository.UserProfileUpdateRepository;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class UserProfileUpdateService {
    @Autowired
    private UserProfileUpdateRepository userProfileRepo;

    public String updateUserProfile(UserProfileUpdate profile){
        UserProfileUpdate user =new UserProfileUpdate();
        user.setUserName(profile.getUserName());
        user.setEmail(profile.getEmail());
        user.setOrganizationName(profile.getOrganizationName());
        user.setDepartment(profile.getDepartment());
        user.setDesignation(profile.getDesignation());
        user.setActive(true);
        userProfileRepo.save(user);
        return "Profile Updated Successfully";
        }
        public List<UserProfileUpdate>getAllProfile(){
            return userProfileRepo.findAll().stream().collect(Collectors.toList());
        }
        public UserProfileUpdate getProfileByEmail(String email){
            UserProfileUpdate user=userProfileRepo.findByEmail(email).orElseThrow(()->new RuntimeException("User not found"));
            return user;
        }
        public UserProfileUpdate updateRole(String email, Role newrole){
            UserProfileUpdate user=userProfileRepo.findByEmail(email).orElseThrow(()->new RuntimeException("User not found"));
            user.setRole(newrole);
            userProfileRepo.save(user);
            return user;
        }
}
