package net.journalappproject.journalApp.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailServiceTest {

    @Autowired
    private EmailService emailService;

    @Test public void testEmailSending(){
        emailService.sendEmail("ashishvishwakarma7529@gmail.com",
                "Test Java MailSender",
                "This is a test email sent from JavaMailSender in Spring Boot.");
    }
}
