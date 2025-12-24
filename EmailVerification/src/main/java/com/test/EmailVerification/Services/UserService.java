package com.test.EmailVerification.Services;

import java.util.Optional;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.test.EmailVerification.Dtos.CreateUserDto;
import com.test.EmailVerification.Entities.ConfirmationToken;
import com.test.EmailVerification.Entities.Role;
import com.test.EmailVerification.Entities.User;
import com.test.EmailVerification.Repositories.ConfirmationTokenRepository;
import com.test.EmailVerification.Repositories.UserRepository;
import com.test.EmailVerification.Utils.JwtUtils;

@Service
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder  passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final EmailService emailService;
    private final ConfirmationTokenRepository confirmationTokenRepository;


    public UserService(UserRepository repository, PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager, JwtUtils jwtUtils, EmailService emailService, ConfirmationTokenRepository confirmationTokenRepository) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtils = jwtUtils;
        this.emailService = emailService;
        this.confirmationTokenRepository = confirmationTokenRepository;
    }

    public String CreateUser(CreateUserDto createUserDto){

        Optional<User> user = repository.findByEmail(createUserDto.getEmail());
        if(user.isPresent()){
            throw new BadCredentialsException("the user exists");
        }

        User newUser = new User();
        newUser.setEmail(createUserDto.getEmail());
        newUser.setUsername(createUserDto.getUsername());
        newUser.setRole(Role.ROLE_USER);

        var password = passwordEncoder.encode(createUserDto.getPassword());

        newUser.setPassword(password);

        var createUser = repository.save(newUser);
        emailService.sendVerificationEmail(newUser.getEmail());
        return jwtUtils.GeneratedToken(createUser);
    }

    public void verifyToken(String confirmationToken){
        Optional<ConfirmationToken> token = confirmationTokenRepository.findByToken(confirmationToken);
        if(token.isPresent()){
            User user = token.get().getUser();
            user.setVerify(true);
            repository.save(user);
        }
    }

}
