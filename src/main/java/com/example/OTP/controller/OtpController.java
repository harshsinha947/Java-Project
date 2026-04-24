package com.example.OTP.controller;

import org.springframework.web.bind.annotation.*;
import com.example.OTP.service.OtpService;

@RestController
@RequestMapping("/auth")
public class OtpController {

    private final OtpService otpService;

    public OtpController(OtpService otpService) {
        this.otpService = otpService;
    }

    // 🔹 Generate OTP
    @GetMapping("/generate/{userId}")
    public String generateOtp(@PathVariable String userId) {
        return "OTP: " + otpService.generateOtp(userId);
    }

    // 🔹 Verify OTP (POST)
    @PostMapping("/verify")
    public String verifyOtp(@RequestParam String userId,
                            @RequestParam String otp) {

        boolean result = otpService.verifyOtp(userId, otp);

        return result ? "✅ OTP Verified" : "❌ Invalid or Expired OTP";
    }
}