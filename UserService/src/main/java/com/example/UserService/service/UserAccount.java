package com.example.UserService.service;



import com.example.UserService.Data.MailDto;
import com.example.UserService.Data.OtpVerification;
import com.example.UserService.Data.User;
import com.example.UserService.Data.UserDto;
import com.example.UserService.EmailClient.EmailFeign;
import com.example.UserService.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class UserAccount {

    private final UserRepository userRepository;
    private final EmailFeign emailFeign;
    private final PasswordEncoder passwordEncoder;
    private final KafkaMailSender kafkaMailSender;

    Map<String,User> tempUsers = new HashMap<>();

    public String generateOtp() {
        return String.valueOf((int)(Math.random() * 900000) + 100000);
    }

    String otp=generateOtp();


    public ResponseEntity<?> createNewUser(@NotNull User user){
        String email = user.getEmail();
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        tempUsers.put(otp,user);

        MailDto info = MailDto.builder()
                .message("OTP FOR ACCOUNT VERIFICATION OF DELIVERY APPLICATION "+otp)
                .receiver(email)
                .build();

        return emailFeign.sendEmail(info);

    }


    public ResponseEntity<?> verifyUser(@NotNull OtpVerification otpVerification){
        if(otp.equals(otpVerification.getOtp())){
            User verifiedUser = tempUsers.get(otp);
            verifiedUser.setVerified(true);
            userRepository.save(verifiedUser);
             tempUsers.remove(otp);
             User user = userRepository.findByEmail(verifiedUser.getEmail());
            MailDto info = MailDto.builder()
                    .message("YOUR ACCOUNT VERIFIED AND CREATED SUCCESSFULLY AND YOUR USERID IS " + user.getId())
                    .receiver(otpVerification.getEmail())
                    .build();
            kafkaMailSender.sendMail(info);

//            emailFeign.sendEmail(info);
            return new ResponseEntity<>("ACCOUNT CREATED SUCCESSFULLY ", HttpStatus.OK);
        }else {
            return new ResponseEntity<>("WRONG OTP ", HttpStatus.UNAUTHORIZED);
        }
    }

    public ResponseEntity<?> getUserForClient(String email) {
        User user = userRepository.findByEmail(email);
        if(user != null) {
            UserDto userDto = UserDto.builder()
                    .Id(user.getId())
                    .Email(user.getEmail())
                    .name(user.getName())
                    .mobile(user.getMobile())
                    .build();
            return new ResponseEntity<>(userDto, HttpStatus.FOUND);
        }else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
