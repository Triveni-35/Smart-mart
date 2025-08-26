package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.config.JwtUtils;
import com.examly.springapp.config.MyUserDetailsService;
import com.examly.springapp.exception.ApiResponse;
import com.examly.springapp.model.LoginDTO;
import com.examly.springapp.model.UserDTO;
import com.examly.springapp.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserService userService;

    private final AuthenticationManager authenticationManager;
    private final MyUserDetailsService myUserDetailsService;
    private final JwtUtils jwtUtils;

    @PostMapping("/register")
    public ResponseEntity<UserDTO> createUser(@Valid @RequestBody UserDTO user){
        log.info("Attemp for Registering user with email : {}",user.getEmail());
        user=userService.createUser(user);
        if(user!=null){
            return ResponseEntity.status(201).body(user);
        }
        else{
            return ResponseEntity.status(401).body(null);
        }
    }
    @PostMapping("/login")
    public ResponseEntity<LoginDTO> loginUser(@Valid @RequestBody LoginDTO loginDetails){
        log.info("Login attempt with user name : {}",loginDetails.getUsername());
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginDetails.getUsername(), loginDetails.getPassword()));
        UserDetails userDetails = myUserDetailsService.loadUserByUsername(loginDetails.getUsername());
        String jwtToken = jwtUtils.createToken(userDetails);
        loginDetails = userService.loginUser(loginDetails);
        loginDetails.setToken(jwtToken);
        return ResponseEntity.status(200).body(loginDetails);
    }
    @PreAuthorize("hasAnyRole('ADMIN')")
    @GetMapping("/user")
    public ResponseEntity<List<UserDTO>> findAllUsers(){
        log.info("Attempt for Fetching all Users");

        List<UserDTO> users=userService.findAllUsers();
        return ResponseEntity.status(200).body(users);
    }
   @PreAuthorize("hasAnyRole('ADMIN')")
    @DeleteMapping("/user/{userId}")
    public ResponseEntity<ApiResponse> deleteUser(@PathVariable Long userId){
        log.info("Attempt for Deleting user by ID :{}",userId);
        userService.deleteUser(userId);
        ApiResponse response = new ApiResponse();
        response.setMessage("user deleted successfully");
        log.info("user deleted successfully");
        return ResponseEntity.status(200).body(response);
    }
}
