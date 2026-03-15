package com.TaskManage.Service;

import java.util.Date;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.TaskManage.DTO.AuthResponseDTO;
import com.TaskManage.DTO.LoggedRequestDTO;
import com.TaskManage.DTO.LoginRequestDTO;
import com.TaskManage.DTO.RegisterRequestDTO;
import com.TaskManage.Entity.TokenBlockList;
import com.TaskManage.Entity.UserAuth;
import com.TaskManage.Enum.Role;
import com.TaskManage.Repository.TokenBlockListRepository;
import com.TaskManage.Repository.UserAuthrepository;
import com.TaskManage.Security.JWTUtil;

import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class UserAuthService {
    @Autowired
    private UserAuthrepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JWTUtil jwtUtil;

    @Autowired
    private TokenBlockListRepository tokenBlockListRepo;

    @Autowired
    private EmailService emailService;

    public void register(RegisterRequestDTO register){
        if(userRepo.findByemail(register.getEmail()).isPresent()){
            throw new RuntimeException("User with this email already exists");
        }
        UserAuth user = new UserAuth();
        user.setUsername(register.getUsername());
        user.setEmail(register.getEmail());
        user.setPassword(passwordEncoder.encode(register.getPassword()));
        user.setRole(Role.valueOf(register.getRole().name()));

        userRepo.save(user);
        
        if(userRepo.findByemail(register.getEmail()).isPresent()){
            throw new RuntimeException("User with this email already exists");
        }
        userRepo.save(user);
        if(userRepo.findByemail(register.getEmail()).isPresent()){
            throw new RuntimeException("User with this email already exists");
        }
    }
    public AuthResponseDTO login(LoginRequestDTO login){
        UserAuth user=userRepo.findByemail(login.getEmail()).orElseThrow(()->new RuntimeException("Invalid email or password"));
        if(!passwordEncoder.matches(login.getPassword(),user.getPassword())){
            throw new RuntimeException("Invalid email or password");
        }
        String token=jwtUtil.generateToken(user);
        return new AuthResponseDTO(token,"Login successful");
    }
    public void forgotPassword(String email){
        UserAuth user=userRepo.findByemail(email).orElseThrow(()->new RuntimeException("User with this email does not exist"));
        String token =UUID.randomUUID().toString();
        user.setResetToken(token);
        user.setResetTokenExpiry(new Date(System.currentTimeMillis()+15*60*1000));
        userRepo.save(user);

        String resetToken="http://localhost:5050/api/Authentication/rest_password?token="+token;

        System.out.println("Password reset token: "+token);

        emailService.sentResetEMail(user.getEmail(), resetToken);
    }
    public void resetPassword(String token,String newPassword){
        UserAuth user=userRepo.findByresetToken(token).orElseThrow(()->new RuntimeException("Invalid or expired reset token"));
        if(user.getResetTokenExpiry().before(new Date())){
            user.setPassword(passwordEncoder.encode(newPassword));
            user.setResetToken(null);
            userRepo.save(user);
        }
    }
    public void loggedout(LoggedRequestDTO loggedOut){
        Claims claims=jwtUtil.getClaims(loggedOut.token);
        TokenBlockList killToken=new TokenBlockList();
        killToken.setToken(loggedOut.token);
        killToken.setExpiry(claims.getExpiration());
        tokenBlockListRepo.save(killToken);
    }
}
