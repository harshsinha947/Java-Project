package com.example.OTP.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.concurrent.TimeUnit;

@Service
public class OtpService {

    private final StringRedisTemplate redisTemplate;

    public OtpService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    // 🔹 Generate OTP
    public String generateOtp(String userId) {

        // 4 digit OTP
        String otp = String.valueOf(new Random().nextInt(9000) + 1000);

        // Save in Redis with 5 min expiry
        redisTemplate.opsForValue().set("otp:" + userId, otp, 5, TimeUnit.MINUTES);

        return otp;
    }

    // 🔹 Verify OTP
    public boolean verifyOtp(String userId, String inputOtp) {

        String storedOtp = redisTemplate.opsForValue().get("otp:" + userId);

        if (storedOtp != null && storedOtp.equals(inputOtp)) {
            redisTemplate.delete("otp:" + userId); // one-time use
            return true;
        }

        return false;
    }
}