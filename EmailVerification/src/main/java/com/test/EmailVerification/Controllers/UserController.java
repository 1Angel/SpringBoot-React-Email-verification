package com.test.EmailVerification.Controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.test.EmailVerification.Dtos.CreateUserDto;
import com.test.EmailVerification.Services.UserService;

@RestController
@RequestMapping("/api/auth")
public class UserController {
    
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<?> Register(@RequestBody CreateUserDto createUserDto){
        var create =service.CreateUser(createUserDto);
        return ResponseEntity.ok().body(create);
    }

    @GetMapping("verify-token")
    public ResponseEntity<?> verifyToken(@RequestParam String token){
        service.verifyToken(token);
        return  ResponseEntity.ok().body("verify");
    }
}
