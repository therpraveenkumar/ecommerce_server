package com.ecommerce.util;

import javax.mail.*;
import javax.mail.internet.*;
import java.util.Properties;

public class SendEmail {
    public static void main(String[] args) {
        // Email configuration
        String from = "raavananecommerce@gmail.com"; // Replace with your Gmail address
        String password = "zxqgchmsesrhdnqy4"; // Replace with Gmail App Password
        String to = "therpraveenkumar@gmail.com"; // Replace with recipient's email
        String host = "smtp.gmail.com";
        String port = "587";

        // Set mail server properties
        Properties properties = new Properties();
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.host", host);
        properties.put("mail.smtp.port", port);
        properties.put("mail.smtp.ssl.protocols", "TLSv1.2"); // Explicitly set TLS 1.2
        properties.put("mail.debug", "true"); // Enable debugging for troubleshooting

        // Create a Session with authentication
        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, password);
            }
        });

        try {
            // Create a MimeMessage object
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
            message.setSubject("Order Confirmation - Tamil Book Store");
            message.setText("வணக்கம்! Your order for Tamil books has been confirmed. Thank you for shopping with us!");

            // Send the email
            Transport.send(message);
            System.out.println("Email sent successfully!");

        } catch (MessagingException e) {
            e.printStackTrace();
            System.out.println("Failed to send email: " + e.getMessage());
        }
    }
}