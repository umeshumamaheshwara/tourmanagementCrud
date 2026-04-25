package com.tekpyramid.tourmanagementcrud.user.controller;

import com.tekpyramid.tourmanagementcrud.common.commonResponse.CommonResponse;
import com.tekpyramid.tourmanagementcrud.notification.email.EmailService;
import com.tekpyramid.tourmanagementcrud.user.dto.authRequestDto.LoginRequestDto;
import com.tekpyramid.tourmanagementcrud.user.dto.userRequestDto.UserRequestDto;
import com.tekpyramid.tourmanagementcrud.user.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {

    private final UserService userService;
/*    private final OtpService otpService;*/
    private final EmailService emailService;

    //  LOGIN (no change)
    @PostMapping("/login")
    public ResponseEntity<CommonResponse> login(@Valid @RequestBody LoginRequestDto loginRequest){

        return ResponseEntity.status(HttpStatus.OK)
                .body(new CommonResponse(false,
                        "Login Successfully",
                        userService.login(loginRequest)));
    }



   /* //  STEP 1: Send OTP
    @PostMapping("/send-otp")
    public ResponseEntity<String> sendOtp(@RequestParam String email){

        String otp = otpService.generateOtp(email);

        emailService.sendEmail(
                email,
                "OTP Verification",
                "Your OTP is: " + otp
        );

        return ResponseEntity.ok("OTP sent successfully");
    }

    //  STEP 2: Verify OTP + Create User
    @PostMapping("/verify-otp")
    public ResponseEntity<CommonResponse> verifyOtp(
            @RequestBody UserRequestDto dto,
            @RequestParam String otp){

        boolean isValid = otpService.validateOtp(dto.getEmail(), otp);

        if (!isValid) {
            throw new RuntimeException("Invalid or expired OTP");
        }

        otpService.clearOtp(dto.getEmail());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new CommonResponse(
                        false,
                        "User registered successfully",
                        userService.addUser(dto)));
    }*/
}