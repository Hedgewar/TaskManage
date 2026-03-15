package com.TaskManage.DTO;

import com.TaskManage.Enum.Role;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter

public class RegisterRequestDTO {
    private String username;
    private String email;
    private String password;
    private Role role;
}
