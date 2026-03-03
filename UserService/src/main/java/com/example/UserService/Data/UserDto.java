package com.example.UserService.Data;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserDto {
    private Long Id;

    private String Email;

    private String mobile;

    private String name;
}
