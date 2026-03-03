package com.example.UserService.Data;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class OtpVerification {

    private String email;

    private String otp;

}
