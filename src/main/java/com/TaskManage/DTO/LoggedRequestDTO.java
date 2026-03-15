package com.TaskManage.DTO;

import java.util.Date;
import lombok.*;
@Getter
@Setter

public class LoggedRequestDTO {
    public String token;
    public Date expiry;

}
