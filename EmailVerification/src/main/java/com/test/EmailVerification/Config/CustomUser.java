package com.test.EmailVerification.Config;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.test.EmailVerification.Entities.User;
import com.test.EmailVerification.Repositories.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class CustomUser implements UserDetailsService{
    
    private final UserRepository userRepository;

    public CustomUser(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmail(username).orElseThrow(()-> new UsernameNotFoundException("user with that username not found"));
    }

    public User loadUserById(Long userId){
        return userRepository.findById(userId).orElseThrow();
    }
}
