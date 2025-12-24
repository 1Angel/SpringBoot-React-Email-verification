package com.test.EmailVerification.Services;

import java.util.Optional;
import java.util.UUID;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.test.EmailVerification.Entities.ConfirmationToken;
import com.test.EmailVerification.Entities.User;
import com.test.EmailVerification.Repositories.ConfirmationTokenRepository;
import com.test.EmailVerification.Repositories.UserRepository;
import com.test.EmailVerification.Utils.EmailUtils;

@Service
public class EmailService {
    
    private final JavaMailSender javaMailSender;
    private final EmailUtils emailUtils;
    private final ConfirmationTokenRepository confirmationTokenRepository;
    private final UserRepository userRepository;

    public EmailService(JavaMailSender javaMailSender, EmailUtils emailUtils, ConfirmationTokenRepository confirmationTokenRepository, UserRepository userRepository) {
        this.javaMailSender = javaMailSender;
        this.emailUtils = emailUtils;
        this.confirmationTokenRepository = confirmationTokenRepository;
        this.userRepository = userRepository;
    }

    public void sendVerificationEmail(String email){
        SimpleMailMessage mailMessage = new SimpleMailMessage();

        String token = emailUtils.createVerificationToken(email);

        String messageUrl = "http://localhost:5173/verify?token="+token;

        mailMessage.setTo(email);
        mailMessage.setSubject("Verify your email! - Test");
        mailMessage.setText(messageUrl);

        javaMailSender.send(mailMessage);

        //save token in db
        saveToken(email, token);
    }

    public void saveToken(String userEmail, String token){
        Optional<User> user = userRepository.findByEmail(userEmail);
        if(user.isPresent()){
            ConfirmationToken newToken = new ConfirmationToken();
            newToken.setToken(token);
            newToken.setUser(user.get());
            confirmationTokenRepository.save(newToken);
        }
    }
}
