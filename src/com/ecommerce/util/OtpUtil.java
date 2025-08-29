package com.ecommerce.util;

import java.util.Random;

public class OtpUtil {
    public static OtpUtil getInstance() {
        return new OtpUtil();
    }

    public static Boolean validateOTP(String otp, String generatedOtp) {
        // Validate the OTP by comparing it with the generated OTP
        return otp != null && otp.equals(generatedOtp);
    }

    /**
     * Generates a random OTP of specified length.
     *
     * @param length the length of the OTP
     * @return a string representing the OTP
     */
    public static String generateOTP(int length) {
        String numbers = "0123456789";
        Random rnd = new Random();
        StringBuilder otp = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            otp.append(numbers.charAt(rnd.nextInt(numbers.length())));
        }
        return otp.toString();
    }
}
