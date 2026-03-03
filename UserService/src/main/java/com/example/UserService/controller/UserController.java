package com.example.UserService.controller;

import com.example.UserService.Data.OtpVerification;
import com.example.UserService.Data.User;
import com.example.UserService.service.UserAccount;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserAccount userAccount;


    @PostMapping("/createUser")
    public ResponseEntity<?> createNewUser(@RequestBody User user){
        return userAccount.createNewUser(user) ;
    }

    @PostMapping("/verifyUser")
    public ResponseEntity<?> verifyUser(@RequestBody OtpVerification otpBody){
        return userAccount.verifyUser(otpBody);
    }

//    @PostMapping("/forgetpass")
//    public String forgetPassword(@RequestBody ForgotPassDTO fpassdto){
//
//    }

    @GetMapping("/getUserForClient")
    public ResponseEntity<?> getUserForClient(String email){
        return userAccount.getUserForClient(email);
    }


}
