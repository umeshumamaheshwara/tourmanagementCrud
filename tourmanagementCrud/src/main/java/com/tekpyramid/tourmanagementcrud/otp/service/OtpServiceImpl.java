/*
package com.tekpyramid.tourmanagementcrud.otp.service;


import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class OtpServiceImpl implements OtpService {

    private final Map<String, String> otpStore = new HashMap<>();
    private final Map<String, LocalDateTime> expiryStore = new HashMap<>();

    @Override
    public String generateOtp(String email) {

        String otp = String.valueOf(100000 + new Random().nextInt(900000));

        otpStore.put(email, otp);
        expiryStore.put(email, LocalDateTime.now().plusMinutes(5));

        return otp;
    }

    @Override
    public boolean validateOtp(String email, String inputOtp) {

        if (!otpStore.containsKey(email)) return false;

        if (LocalDateTime.now().isAfter(expiryStore.get(email))) {
            otpStore.remove(email);
            return false;
        }

        return otpStore.get(email).equals(inputOtp);
    }

    @Override
    public void clearOtp(String email) {
        otpStore.remove(email);
        expiryStore.remove(email);
    }
}
*/
