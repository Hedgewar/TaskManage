package com.TaskManage.DTO;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class ResetPasswordDTO {
    public String token;
    public String newPassword;
}
