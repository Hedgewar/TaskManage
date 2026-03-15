package com.TaskManage.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TaskManage.Entity.UserAuth;

@Repository

public interface UserAuthrepository extends JpaRepository<UserAuth, Long> {
    Optional<UserAuth>findByemail(String email);
    Optional<UserAuth>findByresetToken(String resetToken);
}
