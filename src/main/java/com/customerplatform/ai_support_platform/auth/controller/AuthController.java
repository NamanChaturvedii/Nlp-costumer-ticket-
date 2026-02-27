package com.customerplatform.ai_support_platform.auth.controller;


import com.customerplatform.ai_support_platform.auth.dto.LoginRequest;
import com.customerplatform.ai_support_platform.auth.dto.LoginResponse;
import com.customerplatform.ai_support_platform.auth.dto.SignupRequest;
import com.customerplatform.ai_support_platform.auth.jwt.JwtUtil;
import com.customerplatform.ai_support_platform.user.User;
import com.customerplatform.ai_support_platform.user.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private  final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;


    public AuthController(UserRepository userRepository , JwtUtil jwtUtil, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.jwtUtil= jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request){
        User user =  userRepository.findByEmail(request.getEmail())
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid credentials"));

        if(!passwordEncoder.matches(request.getPassword(),user.getPassword())){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid Credentials");
        }
        String token = jwtUtil.generateToken(user.getId(),user.getRole());
        return new LoginResponse(token, user.getRole());
    }

    @PostMapping("/signup")
    public String signup(@RequestBody SignupRequest request){

        if (request.getName() == null || request.getName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name is required");
        }

        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new RuntimeException("Email already registered");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        System.out.println("NAME = " + request.getName());
        System.out.println("EMAIL = " + request.getEmail());
        System.out.println("PASSWORD = " + request.getPassword());

        user.setRole("USER");

        userRepository.save(user);

        return "User Registered successfully";
    }


}
