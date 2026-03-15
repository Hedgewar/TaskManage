package com.TaskManage.Repository;

import com.TaskManage.Entity.UserProfileUpdate;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface UserProfileUpdateRepository extends JpaRepository<UserProfileUpdate, Long> {
    Optional<UserProfileUpdate> findByEmail(String email);
}
