package com.TaskManage.Security;

import java.security.Key;
import java.util.Date;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.TaskManage.Entity.UserAuth;
import com.TaskManage.Enum.Permission;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component

public class JWTUtil {
    private final Key key;
    private final long expireToken = 1000L * 60 * 60 * 24; // 24 hours

    public JWTUtil(){
        String secret=System.getenv("JWT_SECRET");
        if(secret==null||secret.isEmpty()){
            secret="ThisIsAReallyStrongJWTSecretKey1234567890";
    }
    key=Keys.hmacShaKeyFor(secret.getBytes());
    }
    @SuppressWarnings("deprecation")
    public String generateToken(UserAuth user){
        Set<Permission>permission=RolePermissionConfig.getRoleBasedPermissions().get(user.getRole());
        return Jwts.builder()
            .setSubject(user.getEmail())
            .claim("role",user.getRole().name())
            .claim("permission",permission.stream().map(Enum::name).collect(Collectors.toList()))
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis()+expireToken))
            .signWith(SignatureAlgorithm.HS256,key)
            .compact();
    }
    @SuppressWarnings("UseSpecificCatch")
    public boolean validateToken(String token){
        try{
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return true;
        }catch(Exception e){
            return false;
        }
    }
    public Claims getClaims(String token){
        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody();
    }
    public String getEmail(String token){
        return getClaims(token).getSubject();
    }
}