package com.normdevstorm.renting_platform.dto.user;

import lombok.Data;

@Data
public class LoginRequestDto {
    private String username;
    private String password;
}
