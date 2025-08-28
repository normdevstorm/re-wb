package com.normdevstorm.renting_platform.dto.user;
import com.normdevstorm.renting_platform.common.enums.Role;
import lombok.Data;
import java.io.Serializable;
import java.util.UUID;

@Data
public class UserResponseDto implements Serializable {
    private UUID userId;
    private String username;
    private Role role;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String email;
}
