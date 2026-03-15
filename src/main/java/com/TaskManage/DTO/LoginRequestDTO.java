package com.TaskManage.DTO;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter

public class LoginRequestDTO {
    private String email;
    private String password;
}
