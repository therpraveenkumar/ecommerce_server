package com.ecommerce.util;

import com.as.ecommerce.logging.LoggerHandler;

import javax.mail.*;
import javax.mail.internet.*;
import java.util.Properties;
import java.util.logging.Logger;

public class EmailUtil {
    private static final Logger LOGGER = LoggerHandler.getECommerceLogger();

    public static Boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        return email != null && email.matches(emailRegex);
    }

    public static void sendOtpEmail(String toEmail, String otp) throws MessagingException {
        try{
            if (isValidEmail(toEmail)) {
                LOGGER.info("Sending OTP email to: " + toEmail);
                final String fromEmail = "raavanecommerce@gmail.com"; // sender email
                final String password = "zxqgchmsesrhdnqy4";     // email password or app password

                Properties props = new Properties();
                props.put("mail.smtp.host", "smtp.gmail.com"); // For Gmail
                props.put("mail.smtp.port", "587");            // TLS Port
                props.put("mail.smtp.auth", "true");           // enable authentication
                props.put("mail.smtp.ssl.trust", "smtp.gmail.com");
                props.put("mail.smtp.starttls.enable", "true"); // enable STARTTLS
                props.put("mail.debug", "true");
                props.put("mail.smtp.ssl.protocols", "TLSv1.2");

                Session session = Session.getInstance(props, new javax.mail.Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        LOGGER.info("Authenticating with email: " + fromEmail);
                        return new PasswordAuthentication(fromEmail, password);
                    }
                });
                session.setDebug(true); // Enable debug mode for session
                LOGGER.info("Session created successfully for email: " + fromEmail);

                Message message = new MimeMessage(session);
                message.setFrom(new InternetAddress(fromEmail));
                message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
                message.setSubject("Your OTP Code");
                message.setText("Your OTP is: " + otp);

                Transport.send(message);
                LOGGER.info("OTP email sent successfully to: " + toEmail);
            }else {
                LOGGER.warning("Invalid email address: " + toEmail);
                throw new IllegalArgumentException("Invalid email address: " + toEmail);
            }
        } catch (Exception e) {
            LOGGER.severe("Error in EmailUtil.sendOtpEmail: " + e.getMessage());
            throw e;
        }

    }
}
